package com.p1h.turnieioscoreboard.service;

import com.p1h.turnieioscoreboard.model.BoulderResult;
import com.p1h.turnieioscoreboard.model.BoulderResultDto;
import com.p1h.turnieioscoreboard.repository.BoulderResultRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BoulderResultService {

    private final BoulderResultRepository repository;

    public BoulderResultDto save(BoulderResultDto resultDto) {
        var result = new BoulderResult(
                null,
                resultDto.isZone(),
                resultDto.isTop(),
                resultDto.getZoneAttempts(),
                resultDto.getTopAttempts(),
                resultDto.getTournamentId(),
                resultDto.getPlayerName(),
                resultDto.getBoulderNumber());
        repository.save(result);
        return resultDto;
    }
}
