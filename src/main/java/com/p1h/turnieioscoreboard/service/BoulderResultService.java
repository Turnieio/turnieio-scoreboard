package com.p1h.turnieioscoreboard.service;

import com.p1h.turnieioscoreboard.mapper.BoulderMapper;
import com.p1h.turnieioscoreboard.model.BoulderResult;
import com.p1h.turnieioscoreboard.model.BoulderResultDto;
import com.p1h.turnieioscoreboard.repository.BoulderResultRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BoulderResultService {

    private final BoulderResultRepository repository;

    public BoulderResultDto save(BoulderResultDto resultDto) {
        var points = calculatePoints(resultDto);
        resultDto.setPoints(points);
        BoulderResult result;

        var existingResult = repository
                .findByTournamentIdAndPlayerNameAndBoulderNumber(
                        resultDto.getTournamentId(),
                        resultDto.getPlayerName(),
                        resultDto.getBoulderNumber());

        result = existingResult
                .map(boulderResult -> BoulderMapper
                        .mapBoulderResultDtoToBoulderResultExisting(resultDto, boulderResult.getId()))
                .orElseGet(() -> BoulderMapper.mapBoulderResultDtoToBoulderResult(resultDto));

        repository.save(result);
        return resultDto;
    }

    public List<BoulderResultDto> getResultsFor(String tournamentName) {
        var results = repository.findByTournamentId(tournamentName);

        return results.stream()
                .map(BoulderMapper::mapBoulderResultToBoulderResultDto)
                .toList();
    }

    private double calculatePoints(BoulderResultDto result) {
        var topValue = 15;
        var zoneValue = 10;
        var pointsLostPerAttempt = 0.1;
        var hasTop = result.isTop() ? 1 : 0;
        var hasZone = result.isZone() ? 1 : 0;

        return hasTop * (topValue - ((result.getTopAttempts() - 1) * pointsLostPerAttempt))
                + hasZone * (zoneValue - ((result.getZoneAttempts() - 1) * pointsLostPerAttempt));
    }
}
