package com.p1h.turnieioscoreboard.repository;

import com.p1h.turnieioscoreboard.model.BoulderResult;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface BoulderResultRepository extends MongoRepository<BoulderResult, String> {

    List<BoulderResult> findByTournamentId(String tournamentId);
}
