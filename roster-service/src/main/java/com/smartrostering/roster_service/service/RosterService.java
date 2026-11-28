package com.smartrostering.roster_service.service;

import com.smartrostering.roster_service.repository.RosterRepository;
import org.springframework.stereotype.Service;

@Service
public class RosterService {
    private final RosterRepository rosterRepo;
    public RosterService(RosterRepository rosterRepo){
        this.rosterRepo = rosterRepo;
    }


//    public String getAllRosters() {
//
//    }



}
