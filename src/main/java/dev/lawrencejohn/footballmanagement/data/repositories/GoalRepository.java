package dev.lawrencejohn.footballmanagement.data.repositories;

import dev.lawrencejohn.footballmanagement.data.models.Goal;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface GoalRepository extends MongoRepository<Goal, String> {
    List<Goal> findByFootballMatchId(String footballMatchId);
    long countByPlayerId(String playerId);
}
