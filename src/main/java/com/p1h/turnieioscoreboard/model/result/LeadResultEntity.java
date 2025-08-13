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
@TypeAlias("leadResult")
public class LeadResultEntity extends ResultEntity {
    private boolean leadTop;

    @Override
    public LeadResultDto toDto() {
        return LeadResultDto.builder()
                .tournamentId(getTournamentId())
                .playerName(getPlayerName())
                .points(getPoints())
                .leadTop(isLeadTop())
                .build();
    }
}
