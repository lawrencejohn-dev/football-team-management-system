package dev.lawrencejohn.footballmanagement.data.models;

import dev.lawrencejohn.footballmanagement.data.models.enums.PlayerPosition;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
public class Player {

    @Id
    private String id;
    private String firstName;
    private String lastName;
    private String jerseyNumber;
    private PlayerPosition position;
    private boolean active = true;
    private String teamId;

}
