package dev.lawrencejohn.footballmanagement.services;

import dev.lawrencejohn.footballmanagement.dtos.requests.CreateTeamRequest;
import dev.lawrencejohn.footballmanagement.dtos.responses.TeamResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface TeamService {
    TeamResponse createTeam(CreateTeamRequest request);
    TeamResponse getTeamById(String id);
    List<TeamResponse> getAllTeams();
}
