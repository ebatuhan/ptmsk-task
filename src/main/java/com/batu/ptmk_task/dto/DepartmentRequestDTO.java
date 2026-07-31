package com.batu.ptmk_task.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record DepartmentRequestDTO(
        @Schema(description = "Название подразделения")
        @NotBlank @Size(max = 150) String name) {
}
