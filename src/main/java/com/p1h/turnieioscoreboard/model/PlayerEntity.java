package com.p1h.turnieioscoreboard.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("players")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class PlayerEntity {
    @Id
    private String id;
    private String name;

    private String torunamentId;
}
