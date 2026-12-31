package dev.lawrencejohn.footballmanagement.data.repositories;

import dev.lawrencejohn.footballmanagement.data.models.Player;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface PlayerRepository extends MongoRepository<Player, String> {
    List<Player> findByTeamId(String teamId);
    boolean existsByTeamIdAndJerseyNumber(String teamId, String jerseyNumber);
}
