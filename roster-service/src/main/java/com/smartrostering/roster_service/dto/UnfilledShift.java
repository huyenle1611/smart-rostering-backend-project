package com.smartrostering.roster_service.dto;

// A shift requirement the solver could not fully staff
public record UnfilledShift(
        ShiftRequirement requirement,
        int missingEmployees
) {}
