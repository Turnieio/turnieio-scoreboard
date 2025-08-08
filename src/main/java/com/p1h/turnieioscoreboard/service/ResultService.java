package com.p1h.turnieioscoreboard.service;

import com.p1h.turnieioscoreboard.mapper.ResultMapper;
import com.p1h.turnieioscoreboard.model.LeadResultEntity;
import com.p1h.turnieioscoreboard.model.ResultEntity;
import com.p1h.turnieioscoreboard.model.ResultDto;
import com.p1h.turnieioscoreboard.model.tournament.TournamentType;
import com.p1h.turnieioscoreboard.repository.BoulderResultRepository;
import com.p1h.turnieioscoreboard.repository.LeadResultRepository;
import com.p1h.turnieioscoreboard.repository.ResultRepository;
import com.p1h.turnieioscoreboard.repository.TournamentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ResultService {

    private final ResultRepository resultRepository;
    private final BoulderResultRepository boulderResultRepository;
    private final LeadResultRepository leadResultRepository;
    private final TournamentRepository tournamentRepository;

    public ResultDto save(ResultDto resultDto) {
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
        var result = switch (tournamentType) {
            case BOULDER -> {
                var existingResult = boulderResultRepository
                        .findByTournamentIdAndPlayerNameAndBoulderNumber(
                                resultDto.getTournamentId(),
                                resultDto.getPlayerName(),
                                resultDto.getBoulderNumber());

                yield existingResult
                        .map(boulderResult -> ResultMapper
                                .mapBoulderResultDtoToBoulderResultExisting(resultDto, boulderResult.getId()))
                        .orElseGet(() -> ResultMapper.mapBoulderResultDtoToBoulderResult(resultDto));
            }
            case LEAD -> {
                var existingResult = leadResultRepository.findByTournamentIdAndPlayerName(
                        resultDto.getTournamentId(),
                        resultDto.getPlayerName());
                yield existingResult.map(leadResult -> ResultMapper
                                .mapLeadResultDtoToLeadResultExisting(resultDto, leadResult.getId()))
                        .orElseGet(() -> ResultMapper.mapLeadResultDtoToLeadResult(resultDto));
            }
            case TFT -> null;
        };

        return result;
    }

    private double calculatePoints(ResultDto result, TournamentType tournamentType) {
        var topValue = 15;
        var zoneValue = 10;
        var pointsLostPerAttempt = 0.1;
        var hasTop = result.isTop() ? 1 : 0;
        var hasZone = result.isZone() ? 1 : 0;

        return switch (tournamentType) {
            case BOULDER -> hasTop * (topValue - ((result.getTopAttempts() - 1) * pointsLostPerAttempt))
                    + hasZone * (zoneValue - ((result.getZoneAttempts() - 1) * pointsLostPerAttempt));
            case LEAD -> result.getPoints();
            case TFT -> 0;
        };
    }
}
