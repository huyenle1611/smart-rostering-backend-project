package com.smartrostering.roster_service.controller;

import com.smartrostering.roster_service.service.RosterService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/roster")
public class RosterController {

    private final RosterService rosterService;

    public RosterController(RosterService rosterService){
        this.rosterService = rosterService;
    }

//    @GetMapping("rosters")
//    public ResponseEntity<List<Roster>> getAllRosters(){
//        return rosterService.getAllRosters();
//    }

}
