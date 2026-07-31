package com.batu.ptmk_task.dto;

import java.util.UUID;

import com.batu.ptmk_task.entity.RequestStatus;

import io.swagger.v3.oas.annotations.media.Schema;

public record WorkRequestFilter(
                @Schema(description = "Статус заявки") RequestStatus status,
                @Schema(description = "Идентификатор исполнителя") UUID assigneeId,
                @Schema(description = "Идентификатор подразделения автора") UUID authorDepartmentId,
                @Schema(description = "Только просроченные заявки") Boolean overdue) {
}
