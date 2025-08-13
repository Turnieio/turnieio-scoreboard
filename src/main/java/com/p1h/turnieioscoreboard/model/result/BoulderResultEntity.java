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
@TypeAlias("boulderResult")
public class BoulderResultEntity extends ResultEntity {
    private String boulderNumber;
    private boolean zone;
    private boolean top;
    private int zoneAttempts;
    private int topAttempts;

    @Override
    public BoulderResultDto toDto() {
        return BoulderResultDto.builder()
                .tournamentId(getTournamentId())
                .playerName(getPlayerName())
                .points(getPoints())
                .zone(isZone())
                .top(isTop())
                .zoneAttempts(getZoneAttempts())
                .topAttempts(getTopAttempts())
                .boulderNumber(getBoulderNumber())
                .build();
    }
}
