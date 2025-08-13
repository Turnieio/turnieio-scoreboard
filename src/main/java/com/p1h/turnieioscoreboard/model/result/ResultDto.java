package com.p1h.turnieioscoreboard.model.result;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public abstract class ResultDto {
    private String tournamentId;
    private String playerName;
    private double points;
}
