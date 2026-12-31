package dev.lawrencejohn.footballmanagement.data.repositories;

import dev.lawrencejohn.footballmanagement.data.models.Team;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TeamRepository extends MongoRepository<Team, String> {
    boolean existsByName(String name);
}
