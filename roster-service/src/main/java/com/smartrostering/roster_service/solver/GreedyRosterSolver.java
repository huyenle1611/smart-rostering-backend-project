
package com.smartrostering.roster_service.solver;

import com.smartrostering.roster_service.dto.Availability;
import com.smartrostering.roster_service.dto.Employee;
import com.smartrostering.roster_service.dto.RosterAssignment;
import com.smartrostering.roster_service.dto.RosterInput;
import com.smartrostering.roster_service.dto.RosterResult;
import com.smartrostering.roster_service.dto.ShiftRequirement;
import com.smartrostering.roster_service.dto.UnfilledShift;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class GreedyRosterSolver implements RosterSolver {

    @Override
    public RosterResult generate(RosterInput input) {

        List<RosterAssignment> assignments = new ArrayList<>();
        List<UnfilledShift> unfilledShifts = new ArrayList<>();

        // Process each shift requirement one by one
        for (ShiftRequirement requirement : input.shiftRequirements()) {
            int assignedCount = 0;

            // Find employees who can fill this shift
            for (Employee employee : input.employees()) {
                if (assignedCount >= requirement.requiredEmployees()) {
                    break;
                }

                if (!hasRequiredSkill(employee, requirement)) {
                    continue;
                }

                if (!isAvailable(employee, requirement)) {
                    continue;
                }

                // Skip employees who already have an overlapping shift
                if (hasOverlappingAssignment(employee, requirement, assignments)) {
                    continue;
                }

                // Assign the employee to the shift
                assignments.add(
                        new RosterAssignment(
                                requirement.day(),
                                requirement.startTime(),
                                requirement.endTime(),
                                employee.id(),
                                employee.name(),
                                employee.email(),
                                requirement.requiredSkill()
                        )
                );

                assignedCount++;
            }

            // Record shifts that could not be fully staffed and keep going with the rest
            if (assignedCount < requirement.requiredEmployees()) {
                unfilledShifts.add(
                        new UnfilledShift(requirement, requirement.requiredEmployees() - assignedCount)
                );
            }
        }
        return new RosterResult(assignments, unfilledShifts);
    }

    // Checks whether the employee has the required skill
    private boolean hasRequiredSkill(
            Employee employee,
            ShiftRequirement requirement
    ) {
        return employee.skills().contains(requirement.requiredSkill());
    }

    // Checks whether the employee is available for the entire shift
    private boolean isAvailable(
            Employee employee,
            ShiftRequirement requirement
    ) {
        for (Availability availability : employee.availabilities()) {

            boolean sameDay = availability.day() == requirement.day();

            boolean coversShift =
                    !availability.startTime().isAfter(requirement.startTime())
                            && !availability.endTime().isBefore(requirement.endTime());

            if (sameDay && coversShift) {
                return true;
            }
        }

        return false;
    }

    // Checks whether the employee already has a shift that overlaps with this one.
    private boolean hasOverlappingAssignment(
            Employee employee,
            ShiftRequirement requirement,
            List<RosterAssignment> assignments
    ) {
        for (RosterAssignment assignment : assignments) {

            if (!assignment.employeeId().equals(employee.id())) {
                continue;
            }

            if (assignment.day() != requirement.day()) {
                continue;
            }

            boolean overlaps =
                    requirement.startTime().isBefore(assignment.endTime())
                            && requirement.endTime().isAfter(assignment.startTime());

            if (overlaps) {
                return true;
            }
        }
        return false;
    }
}
