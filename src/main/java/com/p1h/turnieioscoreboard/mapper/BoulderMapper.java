package com.p1h.turnieioscoreboard.mapper;

import com.p1h.turnieioscoreboard.model.BoulderResult;
import com.p1h.turnieioscoreboard.model.BoulderResultDto;

public class BoulderMapper {

    public static BoulderResultDto mapBoulderResultToBoulderResultDto(BoulderResult result) {
        return new BoulderResultDto(
                result.isZone(),
                result.isTop(),
                result.getZoneAttempts(),
                result.getTopAttempts(),
                result.getTournamentId(),
                result.getPlayerName(),
                result.getBoulderNumber(),
                result.getPoints());
    }

    public static BoulderResult mapBoulderResultDtoToBoulderResult(BoulderResultDto resultDto) {
        return  new BoulderResult(
                null,
                resultDto.isZone(),
                resultDto.isTop(),
                resultDto.getZoneAttempts(),
                resultDto.getTopAttempts(),
                resultDto.getTournamentId(),
                resultDto.getPlayerName(),
                resultDto.getBoulderNumber(),
                resultDto.getPoints());
    }

    public static BoulderResult mapBoulderResultDtoToBoulderResultExisting(BoulderResultDto resultDto, String id) {
        return  new BoulderResult(
                id,
                resultDto.isZone(),
                resultDto.isTop(),
                resultDto.getZoneAttempts(),
                resultDto.getTopAttempts(),
                resultDto.getTournamentId(),
                resultDto.getPlayerName(),
                resultDto.getBoulderNumber(),
                resultDto.getPoints());
    }
}
