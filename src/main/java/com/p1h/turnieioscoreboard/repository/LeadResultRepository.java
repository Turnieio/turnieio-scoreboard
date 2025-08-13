package com.p1h.turnieioscoreboard.repository;

import com.p1h.turnieioscoreboard.model.result.LeadResultEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface LeadResultRepository extends MongoRepository<LeadResultEntity, String> {
    Optional<LeadResultEntity> findByTournamentIdAndPlayerName(String tournamentId, String playerName);
}
