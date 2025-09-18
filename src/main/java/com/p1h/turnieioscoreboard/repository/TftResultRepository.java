package com.p1h.turnieioscoreboard.repository;

import com.p1h.turnieioscoreboard.model.result.TftResultEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface TftResultRepository extends MongoRepository<TftResultEntity, String> {

    Optional<TftResultEntity> findByTournamentIdAndPlayerNameAndDayAndGame(
            String tournamentId,
            String playerName,
            Integer day,
            Integer game);
}
