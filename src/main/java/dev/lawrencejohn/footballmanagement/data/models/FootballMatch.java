package dev.lawrencejohn.footballmanagement.data.models;

import dev.lawrencejohn.footballmanagement.data.models.enums.MatchLocation;
import dev.lawrencejohn.footballmanagement.data.models.enums.MatchStatus;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;

@Data
public class FootballMatch {

    @Id
    private String id;
    private String opponent;
    private LocalDateTime matchDate;
    private String venue;
    private MatchLocation location;
    private MatchStatus status = MatchStatus.SCHEDULED;
    private Integer teamScore;
    private Integer opponentScore;
    private String teamId;
}
