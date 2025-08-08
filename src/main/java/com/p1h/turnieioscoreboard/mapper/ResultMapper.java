package com.p1h.turnieioscoreboard.mapper;

import com.p1h.turnieioscoreboard.model.BoulderResultEntity;
import com.p1h.turnieioscoreboard.model.LeadResultEntity;
import com.p1h.turnieioscoreboard.model.ResultDto;

public class ResultMapper {

    public static BoulderResultEntity mapBoulderResultDtoToBoulderResult(ResultDto resultDto) {
        return BoulderResultEntity.builder()
                .tournamentId(resultDto.getTournamentId())
                .playerName(resultDto.getPlayerName())
                .points(resultDto.getPoints())
                .boulderNumber(resultDto.getBoulderNumber())
                .zone(resultDto.isZone())
                .top(resultDto.isTop())
                .zoneAttempts(resultDto.getZoneAttempts())
                .topAttempts(resultDto.getTopAttempts())
                .build();
    }

    public static BoulderResultEntity mapBoulderResultDtoToBoulderResultExisting(ResultDto resultDto, String id) {
        return BoulderResultEntity.builder()
                .id(id)
                .tournamentId(resultDto.getTournamentId())
                .playerName(resultDto.getPlayerName())
                .points(resultDto.getPoints())
                .boulderNumber(resultDto.getBoulderNumber())
                .zone(resultDto.isZone())
                .top(resultDto.isTop())
                .zoneAttempts(resultDto.getZoneAttempts())
                .topAttempts(resultDto.getTopAttempts())
                .build();
    }

    public static LeadResultEntity mapLeadResultDtoToLeadResult(ResultDto resultDto) {
        return LeadResultEntity.builder()
                .tournamentId(resultDto.getTournamentId())
                .playerName(resultDto.getPlayerName())
                .points(resultDto.getPoints())
                .build();
    }

    public static LeadResultEntity mapLeadResultDtoToLeadResultExisting(ResultDto resultDto, String id) {
        return LeadResultEntity.builder()
                .id(id)
                .tournamentId(resultDto.getTournamentId())
                .playerName(resultDto.getPlayerName())
                .points(resultDto.getPoints())
                .build();
    }
}
