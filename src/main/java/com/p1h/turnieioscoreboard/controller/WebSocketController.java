package com.p1h.turnieioscoreboard.controller;

import com.p1h.turnieioscoreboard.model.BoulderResultDto;
import com.p1h.turnieioscoreboard.service.BoulderResultService;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class WebSocketController {

    private final BoulderResultService boulderResultService;
    private final SimpMessagingTemplate messagingTemplate;

    @MessageMapping("/result/update/{tournamentId}")
//    @SendTo("/topic/results")
    public void updateScore(@DestinationVariable String tournamentId, BoulderResultDto resultDto) {
        var result = boulderResultService.save(resultDto);
        messagingTemplate.convertAndSend("/topic/results/" + tournamentId, result);
    }

}
