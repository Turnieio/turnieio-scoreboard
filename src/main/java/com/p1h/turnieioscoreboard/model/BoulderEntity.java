package com.p1h.turnieioscoreboard.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("boulders")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class BoulderEntity {
    @Id
    private String id;
    private int number;

    private String tournamentId;
}
