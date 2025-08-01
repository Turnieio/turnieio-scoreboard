package com.p1h.turnieioscoreboard.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class ResultDto {
    // SHARED
    private String tournamentId;
    private String playerName;
    private double points;

    //BOULDER
    private String boulderNumber;
    private boolean zone;
    private boolean top;
    private int zoneAttempts;
    private int topAttempts;

    //LEAD
    private boolean leadTop;

}
