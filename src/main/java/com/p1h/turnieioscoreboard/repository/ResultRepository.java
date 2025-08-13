package com.p1h.turnieioscoreboard.repository;

import com.p1h.turnieioscoreboard.model.result.ResultEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ResultRepository extends MongoRepository<ResultEntity, String> {

    List<ResultEntity> findByTournamentId(String tournamentId);
}
