package com.smartrostering.roster_service.dto;

import java.util.List;

public record Employee(
        Long id,
        String name,
        String email,
        List<String> skills,
        List<Availability> availabilities
        ) {}