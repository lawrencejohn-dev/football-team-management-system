package dev.lawrencejohn.footballmanagement.services;

import dev.lawrencejohn.footballmanagement.dtos.requests.CreateTeamRequest;
import dev.lawrencejohn.footballmanagement.dtos.responses.TeamResponse;
import org.springframework.stereotype.Service;

@Service
public interface TeamService {
    TeamResponse createTeam(CreateTeamRequest request);
    TeamResponse getTeamById(String id);
}
