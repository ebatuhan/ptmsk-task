package com.batu.ptmk_task.dto;

public record CompletedRequestCountByAssigneeDto(
    EmployeeSummaryResponseDTO employee,
    Long count
) {}
