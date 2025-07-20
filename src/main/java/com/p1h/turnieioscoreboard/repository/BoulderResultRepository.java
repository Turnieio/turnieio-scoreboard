package com.p1h.turnieioscoreboard.repository;

import com.p1h.turnieioscoreboard.model.BoulderResult;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface BoulderResultRepository extends MongoRepository<BoulderResult, String> {

    List<BoulderResult> findByTournamentId(String tournamentId);
    Optional<BoulderResult> findByTournamentIdAndPlayerNameAndBoulderNumber(
            String tournamentId,
            String playerName,
            String boulderNumber);
}
