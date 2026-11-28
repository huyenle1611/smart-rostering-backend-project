
package com.smartrostering.roster_service.dto;

import java.time.DayOfWeek;
import java.time.LocalTime;

public record RosterAssignment(
        DayOfWeek day,
        LocalTime startTime,
        LocalTime endTime,
        Long employeeId,
        String employeeName,
        String employeeEmail,
        String requiredSkill
) {}
