package com.p1h.turnieioscoreboard.service;

import com.p1h.turnieioscoreboard.mapper.BoulderMapper;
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
        var result = BoulderMapper.mapBoulderResultDtoToBoulderResult(resultDto);
        repository.save(result);
        return resultDto;
    }

    public List<BoulderResultDto> getResultsFor(String tournamentName) {
        var results = repository.findByTournamentId(tournamentName);

        return results.stream()
                .map(BoulderMapper::mapBoulderResultToBoulderResultDto)
                .toList();
    }
}
