package com.smartrostering.roster_service.solver;

import com.smartrostering.roster_service.dto.Availability;
import com.smartrostering.roster_service.dto.Employee;
import com.smartrostering.roster_service.dto.RosterInput;
import com.smartrostering.roster_service.dto.RosterResult;
import com.smartrostering.roster_service.dto.ShiftRequirement;
import com.smartrostering.roster_service.mock.MockWorkforceData;
import org.junit.jupiter.api.Test;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GreedyRosterSolverTest {

    private final GreedyRosterSolver solver = new GreedyRosterSolver();

    @Test
    void fillsEveryShiftFromMockData() {
        RosterResult result = solver.generate(new MockWorkforceData().getRosterInput());

        assertEquals(35, result.assignments().size()); // 5 skills x 7 days
        assertEquals(0, result.unfilledCount());
    }

    @Test
    void reportsUnfilledShiftInsteadOfThrowing() {
        Employee barista = new Employee(1L, "A", "a@test.com", List.of("Barista"),
                List.of(new Availability(DayOfWeek.MONDAY, LocalTime.of(9, 0), LocalTime.of(17, 0))));
        ShiftRequirement needsTwo = new ShiftRequirement(DayOfWeek.MONDAY,
                LocalTime.of(9, 0), LocalTime.of(17, 0), "Barista", 2);

        RosterResult result = solver.generate(new RosterInput(List.of(barista), List.of(needsTwo)));

        assertEquals(1, result.assignments().size());
        assertEquals(1, result.unfilledCount());
    }
}
