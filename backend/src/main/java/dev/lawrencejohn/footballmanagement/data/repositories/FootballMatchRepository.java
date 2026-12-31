package dev.lawrencejohn.footballmanagement.data.repositories;

import dev.lawrencejohn.footballmanagement.data.models.FootballMatch;
import dev.lawrencejohn.footballmanagement.data.models.enums.MatchStatus;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface FootballMatchRepository extends MongoRepository<FootballMatch, String> {
    List<FootballMatch> findByTeamId(String teamId);
    List<FootballMatch> findByTeamIdAndStatus(String teamId, MatchStatus status);
}
