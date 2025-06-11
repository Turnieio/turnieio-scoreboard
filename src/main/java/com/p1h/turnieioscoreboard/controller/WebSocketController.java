package com.p1h.turnieioscoreboard.controller;

import com.p1h.turnieioscoreboard.model.BoulderResultDto;
import com.p1h.turnieioscoreboard.service.BoulderResultService;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class WebSocketController {

    private final BoulderResultService boulderResultService;

    @MessageMapping("/result/update")
    @SendTo("/topic/results")
    public BoulderResultDto updateScore(BoulderResultDto resultDto) {
        return boulderResultService.save(resultDto); // save to DB and broadcast to all
    }

}
