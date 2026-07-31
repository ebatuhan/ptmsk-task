package com.batu.ptmk_task.dto;

import com.batu.ptmk_task.entity.RequestStatus;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

public record ChangeWorkRequestStatusDTO(
        @Schema(description = "Новый статус заявки") @NotNull RequestStatus status) {

}
