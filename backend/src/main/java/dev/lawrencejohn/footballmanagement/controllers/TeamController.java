package dev.lawrencejohn.footballmanagement.controllers;

import dev.lawrencejohn.footballmanagement.dtos.requests.CreateTeamRequest;
import dev.lawrencejohn.footballmanagement.dtos.responses.ApiResponse;
import dev.lawrencejohn.footballmanagement.services.TeamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/teams")
public class TeamController {

    @Autowired
    private TeamService teamService;

    @PostMapping
    public ResponseEntity<?> createTeam(@RequestBody CreateTeamRequest request) {

        try{
            return new ResponseEntity<>(new ApiResponse(true, teamService.createTeam(request)), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getTeamById(@PathVariable String id) {
        try{
            return new ResponseEntity<>(new ApiResponse(true, teamService.getTeamById(id)), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping
    public ResponseEntity<?> getAllTeams() {
        try{
            return new ResponseEntity<>(new ApiResponse(true, teamService.getAllTeams()), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }
}