package com.p1h.turnieioscoreboard.controller;

import com.p1h.turnieioscoreboard.model.BoulderResultDto;
import com.p1h.turnieioscoreboard.service.BoulderResultService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/scores/results")
@RequiredArgsConstructor
public class BoulderResultController {

    private final BoulderResultService service;

    @GetMapping("{tournamentName}")
    public List<BoulderResultDto> getResultsBy(@PathVariable String tournamentName) {
        return service.getResultsFor(tournamentName);
    }
}
