package com.p1h.turnieioscoreboard.repository;

import com.p1h.turnieioscoreboard.model.result.BoulderResultEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface BoulderResultRepository extends MongoRepository<BoulderResultEntity, String> {

    Optional<BoulderResultEntity> findByTournamentIdAndPlayerNameAndBoulderNumber(
            String tournamentId,
            String playerName,
            String boulderNumber);
}
