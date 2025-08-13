package com.p1h.turnieioscoreboard.model.result;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Data
@NoArgsConstructor
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class LeadResultDto extends ResultDto {
    private boolean leadTop;
}
