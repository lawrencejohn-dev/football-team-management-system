package dev.lawrencejohn.footballmanagement.dtos.requests;

import lombok.Data;

@Data
public class CreateTeamRequest {

    private String name;
    private String description;
}
