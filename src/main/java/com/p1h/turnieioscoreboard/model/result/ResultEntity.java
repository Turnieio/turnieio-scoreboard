package com.p1h.turnieioscoreboard.model.result;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("results")
@AllArgsConstructor
@NoArgsConstructor
@Data
@SuperBuilder
public abstract class ResultEntity {
    @Id
    private String id;

    private String tournamentId;
    private String playerName;
    private double points;

    public abstract ResultDto toDto();
}
