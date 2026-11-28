package com.smartrostering.roster_service.dto;

import java.util.List;

public record RosterInput(
    List<Employee> employees,
    List<ShiftRequirement> shiftRequirements
    ){}
