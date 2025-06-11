package com.p1h.turnieioscoreboard.repository;

import com.p1h.turnieioscoreboard.model.ScoreEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ScoreboardRepository extends MongoRepository<ScoreEntity, String> {
}
