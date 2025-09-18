package com.p1h.turnieioscoreboard.model.result;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.springframework.data.annotation.TypeAlias;

@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@Data
@NoArgsConstructor
@AllArgsConstructor
@TypeAlias("tftResult")
public class TftResultEntity extends ResultEntity {
    private Integer day;
    private Integer game;

    @Override
    public TftResultDto toDto() {
        return TftResultDto.builder()
                .tournamentId(getTournamentId())
                .playerName(getPlayerName())
                .points(getPoints())
                .day(getDay())
                .game(getGame())
                .build();
    }
}
