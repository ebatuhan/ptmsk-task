package com.batu.ptmk_task.dto;

import java.time.Instant;
import java.util.UUID;

import com.batu.ptmk_task.entity.RequestStatus;

public record WorkRequestResponseDTO(
        UUID number,
        Instant createdAt,
        EmployeeSummaryResponseDTO author,
        EmployeeSummaryResponseDTO assignee,
        String description,
        Instant dueAt,
        RequestStatus status) {
}
