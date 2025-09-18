package com.p1h.turnieioscoreboard.mapper;

import com.p1h.turnieioscoreboard.model.result.*;

public class ResultMapper {

    public static BoulderResultEntity mapBoulderResultDtoToBoulderResult(BoulderResultDto boulderResultDto) {
        return BoulderResultEntity.builder()
                .tournamentId(boulderResultDto.getTournamentId())
                .playerName(boulderResultDto.getPlayerName())
                .points(boulderResultDto.getPoints())
                .boulderNumber(boulderResultDto.getBoulderNumber())
                .zone(boulderResultDto.isZone())
                .top(boulderResultDto.isTop())
                .zoneAttempts(boulderResultDto.getZoneAttempts())
                .topAttempts(boulderResultDto.getTopAttempts())
                .build();
    }

    public static BoulderResultEntity mapBoulderResultDtoToBoulderResultExisting(BoulderResultDto boulderResultDto, String id) {
        return BoulderResultEntity.builder()
                .id(id)
                .tournamentId(boulderResultDto.getTournamentId())
                .playerName(boulderResultDto.getPlayerName())
                .points(boulderResultDto.getPoints())
                .boulderNumber(boulderResultDto.getBoulderNumber())
                .zone(boulderResultDto.isZone())
                .top(boulderResultDto.isTop())
                .zoneAttempts(boulderResultDto.getZoneAttempts())
                .topAttempts(boulderResultDto.getTopAttempts())
                .build();
    }

    public static LeadResultEntity mapLeadResultDtoToLeadResult(LeadResultDto leadResultDto) {
        return LeadResultEntity.builder()
                .tournamentId(leadResultDto.getTournamentId())
                .playerName(leadResultDto.getPlayerName())
                .points(leadResultDto.getPoints())
                .build();
    }

    public static LeadResultEntity mapLeadResultDtoToLeadResultExisting(LeadResultDto leadResultDto, String id) {
        return LeadResultEntity.builder()
                .id(id)
                .tournamentId(leadResultDto.getTournamentId())
                .playerName(leadResultDto.getPlayerName())
                .points(leadResultDto.getPoints())
                .build();
    }

    public static TftResultEntity mapTftResultDtoToTftResult(TftResultDto tftResultDto) {
        return TftResultEntity.builder()
                .tournamentId(tftResultDto.getTournamentId())
                .playerName(tftResultDto.getPlayerName())
                .points(tftResultDto.getPoints())
                .day(tftResultDto.getDay())
                .game(tftResultDto.getGame())
                .build();
    }

    public static TftResultEntity mapTftResultDtoToTftResultExisting(TftResultDto tftResultDto, String id) {
        return TftResultEntity.builder()
                .id(id)
                .tournamentId(tftResultDto.getTournamentId())
                .playerName(tftResultDto.getPlayerName())
                .points(tftResultDto.getPoints())
                .day(tftResultDto.getDay())
                .game(tftResultDto.getGame())
                .build();
    }
}
