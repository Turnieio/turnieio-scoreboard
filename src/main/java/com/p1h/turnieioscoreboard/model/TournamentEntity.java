package com.p1h.turnieioscoreboard.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document("tournaments")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TournamentEntity {
    @Id
    private String id;
    private String name;
    private String type; //TODO: should be ENUM

    private List<PlayerEntity> players;
    private List<BoulderEntity> boulders;
}
