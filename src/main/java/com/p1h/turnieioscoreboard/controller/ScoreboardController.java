package com.p1h.turnieioscoreboard.controller;

import com.p1h.turnieioscoreboard.model.ScoreEntity;
import com.p1h.turnieioscoreboard.service.ScoreboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/scores")
@RequiredArgsConstructor
public class ScoreboardController {

    private final ScoreboardService service;

    @PostMapping
    public ResponseEntity<ScoreEntity> save(@RequestBody ScoreEntity score) {
        var saved = service.save(score);
        return ResponseEntity.ok(saved);
    }

//    @GetMapping("/{tournamentId}")
//    public ResponseEntity<List<ScoreEntry>> getByTournament(@PathVariable String tournamentId) {
//        return ResponseEntity.ok(service.getByTournament(tournamentId));
//    }
}
