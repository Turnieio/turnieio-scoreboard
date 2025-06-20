package com.p1h.turnieioscoreboard.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("boulderResults")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class BoulderResult {
    @Id
    private String id;

    private boolean zone;
    private boolean top;
    private int zoneAttempts;
    private int topAttempts;

    private String tournamentId;
    private String playerName;
    private String boulderNumber;

    private double points;
}
