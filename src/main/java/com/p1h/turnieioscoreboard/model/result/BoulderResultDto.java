package com.p1h.turnieioscoreboard.model.result;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Data
@NoArgsConstructor
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class BoulderResultDto extends ResultDto {
    private String boulderNumber;
    private boolean zone;
    private boolean top;
    private int zoneAttempts;
    private int topAttempts;
}
