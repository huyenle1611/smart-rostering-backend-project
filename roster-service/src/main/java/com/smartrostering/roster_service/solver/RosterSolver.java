package com.smartrostering.roster_service.solver;

import com.smartrostering.roster_service.dto.RosterInput;
import com.smartrostering.roster_service.dto.RosterResult;

public interface RosterSolver {
    // Generates employee assignments based on the roster input.
    // Shifts that cannot be fully staffed are reported in the result instead of failing the whole roster.
    RosterResult generate(RosterInput input);
}
