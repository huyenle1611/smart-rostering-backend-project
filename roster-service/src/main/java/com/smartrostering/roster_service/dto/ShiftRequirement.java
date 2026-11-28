package com.smartrostering.roster_service.dto;

import java.time.DayOfWeek;
import java.time.LocalTime;

public record ShiftRequirement(
        DayOfWeek day,
        LocalTime startTime,
        LocalTime endTime,
        String requiredSkill,
        int requiredEmployees
) {}