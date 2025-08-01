package com.p1h.turnieioscoreboard.controller;

import com.p1h.turnieioscoreboard.model.ResultDto;
import com.p1h.turnieioscoreboard.service.ResultService;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class WebSocketController {

    private final ResultService resultService;
    private final SimpMessagingTemplate messagingTemplate;

    @MessageMapping("/result/update/{tournamentId}")
    public void updateScore(@DestinationVariable String tournamentId, ResultDto resultDto) {
        var result = resultService.save(resultDto);
        messagingTemplate.convertAndSend("/topic/results/" + tournamentId, result);
    }

}
