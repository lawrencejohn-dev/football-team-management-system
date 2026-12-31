package dev.lawrencejohn.footballmanagement.services;

import dev.lawrencejohn.footballmanagement.data.models.Team;
import dev.lawrencejohn.footballmanagement.data.repositories.TeamRepository;
import dev.lawrencejohn.footballmanagement.dtos.requests.CreateTeamRequest;
import dev.lawrencejohn.footballmanagement.dtos.responses.TeamResponse;
import dev.lawrencejohn.footballmanagement.exceptions.InvalidTeamDataException;
import dev.lawrencejohn.footballmanagement.exceptions.TeamAlreadyExistsException;
import dev.lawrencejohn.footballmanagement.exceptions.TeamNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static dev.lawrencejohn.footballmanagement.utils.TeamMapper.toResponse;

@Service
public class TeamServiceImpl implements TeamService {

    @Autowired
    private TeamRepository teamRepository;

    @Override
    public TeamResponse createTeam(CreateTeamRequest request) {
        if(request.getName() == null || request.getName().isBlank()) {
            throw new InvalidTeamDataException("Team name is required");
        }

        String name = request.getName().trim();

        if(teamRepository.existsByName(name)) {
            throw new TeamAlreadyExistsException(name);
        }

        Team team = new Team();
        team.setName(name);
        team.setDescription(request.getDescription());

        Team savedTeam = teamRepository.save(team);

        return toResponse(savedTeam);
    }

    @Override
    public TeamResponse getTeamById(String id) {
        if(id == null || id.isBlank()) {
            throw new InvalidTeamDataException("Team ID is required");
        }

        Optional<Team> optionalTeam = teamRepository.findById(id);

        if(optionalTeam.isEmpty()) {
            throw new TeamNotFoundException(id);
        }

        Team team = optionalTeam.get();

        return toResponse(team);
    }

    @Override
    public List<TeamResponse> getAllTeams() {
        List<Team> teams = teamRepository.findAll();

        List<TeamResponse> teamResponses = new ArrayList<>();

        for(Team team : teams) {
            TeamResponse response = toResponse(team);
            teamResponses.add(response);
        }

        return teamResponses;
    }
}
