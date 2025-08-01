package com.p1h.turnieioscoreboard.model.tournament;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.springframework.data.annotation.TypeAlias;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@Data
@NoArgsConstructor
@AllArgsConstructor
@TypeAlias("boulder")
public class BoulderTournamentEntity extends TournamentEntity {
    private List<Integer> boulders;

    @Override
    public TournamentDto toDto() {
        return TournamentDto.builder()
                .name(getName())
                .type(getType())
                .stage(getStage())
                .players(getPlayers())
                .boulders(getBoulders())
                .build();
    }
}
