package com.p1h.turnieioscoreboard.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("score")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ScoreEntity {
    @Id
    private String id;
    private String score;
}
