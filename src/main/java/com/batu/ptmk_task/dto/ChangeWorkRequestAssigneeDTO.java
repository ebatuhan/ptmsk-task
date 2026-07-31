package com.batu.ptmk_task.dto;

import java.util.UUID;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

public record ChangeWorkRequestAssigneeDTO(
        @Schema(description = "Идентификатор нового исполнителя") @NotNull UUID assigneeId

) {
}
