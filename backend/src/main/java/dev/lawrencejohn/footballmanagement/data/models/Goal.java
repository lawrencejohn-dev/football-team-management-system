package dev.lawrencejohn.footballmanagement.data.models;

import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
public class Goal {

    @Id
    private String id;
    private Integer minute;
    private String playerId;
    private String footballMatchId;
}
