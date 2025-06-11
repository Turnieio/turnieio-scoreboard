package com.p1h.turnieioscoreboard.service;

import com.p1h.turnieioscoreboard.model.ScoreEntity;
import com.p1h.turnieioscoreboard.repository.ScoreboardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ScoreboardService {

    private final ScoreboardRepository repository;

    public ScoreEntity save(ScoreEntity score) {
        return repository.save(score);
    }

//    public List<ScoreEntry> getByTournament(String tournamentId) {
//        return repository.findByTournamentId(tournamentId);
//    }
}