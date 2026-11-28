package com.smartrostering.roster_service.dto;

import java.util.List;

// Output of a roster solver: the assignments made plus the shifts that could not be fully staffed
public record RosterResult(
        List<RosterAssignment> assignments,
        List<UnfilledShift> unfilledShifts
) {
    // Total number of missing employees across all shifts (maps to roster.unfilled_count)
    public int unfilledCount() {
        return unfilledShifts.stream().mapToInt(UnfilledShift::missingEmployees).sum();
    }
}
