package com.p1h.turnieioscoreboard.controller;

import com.p1h.turnieioscoreboard.model.BoulderResultDto;
import com.p1h.turnieioscoreboard.model.ScoreEntity;
import com.p1h.turnieioscoreboard.service.BoulderResultService;
import com.p1h.turnieioscoreboard.service.ScoreboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class WebSocketController {

    private final ScoreboardService service;
    private final BoulderResultService boulderResultService;

    @MessageMapping("/score/update")
    @SendTo("/topic/scores")
    public ScoreEntity updateScore(ScoreEntity score) {
        return service.save(score); // save to DB and broadcast to all
    }

    @MessageMapping("/result/update")
    @SendTo("/topic/results")
    public BoulderResultDto updateScore(BoulderResultDto resultDto) {
        return boulderResultService.save(resultDto); // save to DB and broadcast to all
    }

}
