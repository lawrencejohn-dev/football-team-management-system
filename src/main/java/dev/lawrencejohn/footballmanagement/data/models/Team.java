package dev.lawrencejohn.footballmanagement.data.models;

import lombok.Data;
import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;

@Data
public class Team {

    @Id
    private String id;
    private String name;
    private String description;
}
