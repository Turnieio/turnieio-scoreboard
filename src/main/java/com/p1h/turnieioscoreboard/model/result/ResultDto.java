package com.p1h.turnieioscoreboard.model.result;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = BoulderResultDto.class, name = "BOULDER"),
        @JsonSubTypes.Type(value = LeadResultDto.class, name = "LEAD"),
        @JsonSubTypes.Type(value = TftResultDto.class, name = "TFT")
})
public abstract class ResultDto {
    private String tournamentId;
    private String playerName;
    private double points;
}
