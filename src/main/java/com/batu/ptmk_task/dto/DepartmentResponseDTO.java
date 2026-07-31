package com.batu.ptmk_task.dto;

import java.util.UUID;

public record DepartmentResponseDTO(
        UUID departmentId,
        String name) {}
