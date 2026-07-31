package com.batu.ptmk_task.dto;

import java.util.UUID;

public record EmployeeSummaryResponseDTO(
                UUID employeeId,
                String firstName,
                String lastName,
                String middleName,
                UUID departmentId,
                String departmentName,
                UUID positionId,
                String positionName) {
}
