package dev.lawrencejohn.footballmanagement.utils;

import dev.lawrencejohn.footballmanagement.data.models.Team;
import dev.lawrencejohn.footballmanagement.dtos.responses.TeamResponse;

public class TeamMapper {

    public static TeamResponse toResponse(Team team) {
        TeamResponse response = new TeamResponse();

        response.setId(team.getId());
        response.setName(team.getName());
        response.setDescription(team.getDescription());
        return response;
    }
}
