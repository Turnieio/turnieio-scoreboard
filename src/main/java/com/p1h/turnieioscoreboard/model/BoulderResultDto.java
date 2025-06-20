package com.p1h.turnieioscoreboard.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class BoulderResultDto {

    private boolean zone;
    private boolean top;
    private int zoneAttempts;
    private int topAttempts;

    private String tournamentId;
    private String playerName;
    private String boulderNumber;

    private double points;
}
