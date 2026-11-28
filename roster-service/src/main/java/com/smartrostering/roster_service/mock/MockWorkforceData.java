package com.smartrostering.roster_service.mock;

import com.smartrostering.roster_service.dto.Availability;
import com.smartrostering.roster_service.dto.Employee;
import com.smartrostering.roster_service.dto.RosterInput;
import com.smartrostering.roster_service.dto.ShiftRequirement;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Component;

// Temporary stand-in for data that will come from workforce-service
@Component
public class MockWorkforceData {

    private static final LocalTime SHIFT_START = LocalTime.of(9, 0);
    private static final LocalTime SHIFT_END = LocalTime.of(17, 0);

    public RosterInput getRosterInput() {

        // Every skill required below is covered by at least one employee on every day,
        // so the greedy solver can fill the whole week.
        List<Employee> employees = List.of(
                employee(101L, "Lucy", "lucy@test.com", List.of("Barista"), DayOfWeek.values()),
                employee(102L, "Bob", "bob@test.com", List.of("Cashier", "FOH"), DayOfWeek.values()),
                employee(103L, "Charlie", "charlie@test.com", List.of("Cashier", "Barista"), DayOfWeek.values()),
                employee(104L, "Dana", "dana@test.com", List.of("FOH"), DayOfWeek.values()),
                employee(105L, "Ethan", "ethan@test.com", List.of("BOH"), DayOfWeek.values()),
                employee(106L, "Fiona", "fiona@test.com", List.of("Manager", "FOH"), DayOfWeek.values())
        );

        List<ShiftRequirement> shiftRequirements = new ArrayList<>();

        List<String> requiredSkills = List.of(
                "Barista",
                "Cashier",
                "FOH",
                "BOH",
                "Manager"
        );

        for (DayOfWeek day : DayOfWeek.values()) {
            for (String skill : requiredSkills) {
                shiftRequirements.add(
                        new ShiftRequirement(day, SHIFT_START, SHIFT_END, skill, 1)
                );
            }
        }
        return new RosterInput(employees, shiftRequirements);
    }

    private Employee employee(Long id, String name, String email, List<String> skills, DayOfWeek... days) {
        List<Availability> availabilities = Arrays.stream(days)
                .map(day -> new Availability(day, SHIFT_START, SHIFT_END))
                .toList();
        return new Employee(id, name, email, skills, availabilities);
    }
}
