package com.p1h.turnieioscoreboard.controller;

import com.p1h.turnieioscoreboard.model.result.ResultDto;
import com.p1h.turnieioscoreboard.service.ResultService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/scores/results")
@RequiredArgsConstructor
public class ResultController {

    private final ResultService service;

    @GetMapping("{tournamentName}")
    public List<ResultDto> getResultsBy(@PathVariable String tournamentName) {
        return service.getResultsFor(tournamentName);
    }
}
