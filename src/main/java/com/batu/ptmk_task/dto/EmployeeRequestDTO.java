package com.batu.ptmk_task.dto;

import java.util.UUID;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record EmployeeRequestDTO(
        @Schema(description = "Имя") @NotBlank @Size(max = 100) String firstName,
        @Schema(description = "Фамилия") @NotBlank @Size(max = 100) String lastName,
        @Schema(description = "Отчество") @Size(max = 100) String middleName,
        @Schema(description = "Идентификатор подразделения") @NotNull UUID departmentId,
        @Schema(description = "Идентификатор должности") @NotNull UUID positionId) {
}
