package com.p1h.turnieioscoreboard.service;

import com.p1h.turnieioscoreboard.mapper.ResultMapper;
import com.p1h.turnieioscoreboard.model.BoulderResultEntity;
import com.p1h.turnieioscoreboard.model.LeadResultEntity;
import com.p1h.turnieioscoreboard.model.ResultDto;
import com.p1h.turnieioscoreboard.model.ResultEntity;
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
                TournamentType.BOULDER, resultDto -> createOrUpdateResult(
                        resultDto,
                        this::findBoulderResult,
                        ResultMapper::mapBoulderResultDtoToBoulderResultExisting,
                        ResultMapper::mapBoulderResultDtoToBoulderResult
                ),
                TournamentType.LEAD, resultDto -> createOrUpdateResult(
                        resultDto,
                        this::findLeadResult,
                        ResultMapper::mapLeadResultDtoToLeadResultExisting,
                        ResultMapper::mapLeadResultDtoToLeadResult
                )
        );
    }

    public Function<ResultDto, ResultEntity> getHandler(TournamentType type) {
        return handlers.get(type);
    }

    private <R extends ResultEntity> R createOrUpdateResult(
            ResultDto resultDto,
            Function<ResultDto, Optional<R>> findExisting,
            BiFunction<ResultDto, String, R> mapExisting,
            Function<ResultDto, R> mapNew) {
        return findExisting
                .apply(resultDto)
                .map(existing -> mapExisting.apply(resultDto, existing.getId()))
                .orElseGet(() -> mapNew.apply(resultDto));
    }

    private Optional<BoulderResultEntity> findBoulderResult(ResultDto dto) {
        return boulderResultRepository.findByTournamentIdAndPlayerNameAndBoulderNumber(
                dto.getTournamentId(), dto.getPlayerName(), dto.getBoulderNumber());
    }

    private Optional<LeadResultEntity> findLeadResult(ResultDto dto) {
        return leadResultRepository.findByTournamentIdAndPlayerName(
                dto.getTournamentId(), dto.getPlayerName());
    }

}
