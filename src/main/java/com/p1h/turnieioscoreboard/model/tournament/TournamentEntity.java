package com.p1h.turnieioscoreboard.model.tournament;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document(collection = "tournaments")
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public abstract class TournamentEntity {
    @Id
    private String id;
    private String name;
    private TournamentStage stage;
    private TournamentType type;

    private List<String> players;

    public abstract TournamentDto toDto();
}