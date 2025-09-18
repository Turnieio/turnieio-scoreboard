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
@TypeAlias("tft")
public class TftTournamentEntity extends TournamentEntity {
    private int days;
    private int games;
    private TftFinalFormat finalFormat;

    @Override
    public TournamentDto toDto() {
        return TournamentDto.builder()
                .name(getName())
                .type(getType())
                .stage(getStage())
                .players(getPlayers())
                .days(getDays())
                .games(getGames())
                .finalFormat(getFinalFormat())
                .build();
    }
}
