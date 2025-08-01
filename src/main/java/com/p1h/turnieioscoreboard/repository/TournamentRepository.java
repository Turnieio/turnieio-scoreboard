package com.p1h.turnieioscoreboard.repository;

import com.p1h.turnieioscoreboard.model.tournament.TournamentEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TournamentRepository extends MongoRepository<TournamentEntity, String> {
    TournamentEntity findByName(String name);
}
