package com.p1h.turnieioscoreboard.model.tournament;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class TournamentDto {
    private String name;
    private TournamentType type;
    private TournamentStage stage;
    private List<String> players;

    //Optional values tied to tournament type
    private List<Integer> boulders;
    private Integer moves;

    // TFT
    private Integer days;
    private Integer games;
    private TftFinalFormat finalFormat;
}
