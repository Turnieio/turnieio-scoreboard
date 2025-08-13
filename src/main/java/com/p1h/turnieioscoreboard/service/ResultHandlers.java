package com.p1h.turnieioscoreboard.service;

import com.p1h.turnieioscoreboard.mapper.ResultMapper;
import com.p1h.turnieioscoreboard.model.result.*;
import com.p1h.turnieioscoreboard.model.tournament.TournamentType;
import com.p1h.turnieioscoreboard.repository.BoulderResultRepository;
import com.p1h.turnieioscoreboard.repository.LeadResultRepository;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.function.Function;

@Component
public class ResultHandlers {
    private final Map<TournamentType, Function<ResultDto, ResultEntity>> handlers;
    private final BoulderResultRepository boulderResultRepository;
    private final LeadResultRepository leadResultRepository;
    public ResultHandlers(
            BoulderResultRepository boulderResultRepository,
            LeadResultRepository leadResultRepository) {
        this.boulderResultRepository = boulderResultRepository;
        this.leadResultRepository = leadResultRepository;
        handlers = Map.of(
                TournamentType.BOULDER, dto -> {
                    if (dto instanceof BoulderResultDto boulderDto) {
                        return createOrUpdateResult(
                                boulderDto,
                                this::findBoulderResult,
                                ResultMapper::mapBoulderResultDtoToBoulderResultExisting,
                                ResultMapper::mapBoulderResultDtoToBoulderResult
                        );
                    }
                    throw new IllegalArgumentException("Expected BoulderResultDto for BOULDER type");
                },
                TournamentType.LEAD, dto -> {
                    if (dto instanceof LeadResultDto leadDto) {
                        return createOrUpdateResult(
                                leadDto,
                                this::findLeadResult,
                                ResultMapper::mapLeadResultDtoToLeadResultExisting,
                                ResultMapper::mapLeadResultDtoToLeadResult
                        );
                    }
                    throw new IllegalArgumentException("Expected LeadResultDto for LEAD type");
                }
        );
    }

    public Function<ResultDto, ResultEntity> getHandler(TournamentType type) {
        return handlers.get(type);
    }

    private <D extends ResultDto, R extends ResultEntity> R createOrUpdateResult(
            D resultDto,
            Function<D, Optional<R>> findExisting,
            BiFunction<D, String, R> mapExisting,
            Function<D, R> mapNew) {
        return findExisting
                .apply(resultDto)
                .map(existing -> mapExisting.apply(resultDto, existing.getId()))
                .orElseGet(() -> mapNew.apply(resultDto));
    }

    private Optional<BoulderResultEntity> findBoulderResult(BoulderResultDto dto) {
        return boulderResultRepository.findByTournamentIdAndPlayerNameAndBoulderNumber(
                dto.getTournamentId(), dto.getPlayerName(), dto.getBoulderNumber());
    }

    private Optional<LeadResultEntity> findLeadResult(LeadResultDto dto) {
        return leadResultRepository.findByTournamentIdAndPlayerName(
                dto.getTournamentId(), dto.getPlayerName());
    }

}
