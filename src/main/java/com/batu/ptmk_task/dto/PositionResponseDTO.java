package com.batu.ptmk_task.dto;

import java.util.UUID;

public record PositionResponseDTO(
    UUID positionId,
    String name
) {

}
