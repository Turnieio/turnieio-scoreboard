package com.p1h.turnieioscoreboard.model.tournament;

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
@TypeAlias("lead")
public class LeadTournamentEntity extends TournamentEntity {
    private int moves;

    @Override
    public TournamentDto toDto() {
        return TournamentDto.builder()
                .name(getName())
                .type(getType())
                .stage(getStage())
                .players(getPlayers())
                .moves(getMoves())
                .build();
    }
}
