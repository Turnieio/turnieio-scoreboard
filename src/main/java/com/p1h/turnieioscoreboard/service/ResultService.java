package com.p1h.turnieioscoreboard.service;

import com.p1h.turnieioscoreboard.model.result.BoulderResultDto;
import com.p1h.turnieioscoreboard.model.result.ResultDto;
import com.p1h.turnieioscoreboard.model.result.ResultEntity;
import com.p1h.turnieioscoreboard.model.tournament.TournamentType;
import com.p1h.turnieioscoreboard.repository.ResultRepository;
import com.p1h.turnieioscoreboard.repository.TournamentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ResultService {

    private final ResultRepository resultRepository;
    private final TournamentRepository tournamentRepository;
    private final ResultHandlers resultHandlers;

    public <T extends ResultDto> T save(T resultDto) {
        var tournamentType = tournamentRepository.findByName(resultDto.getTournamentId()).getType();

        var points = calculatePoints(resultDto, tournamentType);
        resultDto.setPoints(points);
        var result = createResult(resultDto, tournamentType);

        resultRepository.save(result);
        return resultDto;
    }

    public List<ResultDto> getResultsFor(String tournamentName) {
        var results = resultRepository.findByTournamentId(tournamentName);

        return results.stream()
                .map(ResultEntity::toDto)
                .toList();
    }

    private ResultEntity createResult(ResultDto resultDto, TournamentType tournamentType) {
        var handler = resultHandlers.getHandler(tournamentType);

        if (handler == null) {
            throw new IllegalArgumentException("No handler for type: " + tournamentType);
        }

        return handler.apply(resultDto);
    }

    private double calculatePoints(ResultDto result, TournamentType tournamentType) {
        return switch (tournamentType) {
            case BOULDER -> {
                if (result instanceof BoulderResultDto boulderResult) {
                    var topValue = 15;
                    var zoneValue = 10;
                    var pointsLostPerAttempt = 0.1;
                    var hasTop = boulderResult.isTop() ? 1 : 0;
                    var hasZone = boulderResult.isZone() ? 1 : 0;
                    yield hasTop * (topValue - ((boulderResult.getTopAttempts() - 1) * pointsLostPerAttempt))
                            + hasZone * (zoneValue - ((boulderResult.getZoneAttempts() - 1) * pointsLostPerAttempt));
                }
                throw new IllegalArgumentException("BoulderResultDto expected for BOULDER type");
            }
            case LEAD -> result.getPoints();
            case TFT -> 0;
        };
    }
}
