package com.p1h.turnieioscoreboard.repository;

import com.p1h.turnieioscoreboard.model.BoulderResult;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface BoulderResultRepository extends MongoRepository<BoulderResult, String> {
}
