package com.batu.ptmk_task.dto.converter;

import org.springframework.stereotype.Component;

import com.batu.ptmk_task.dto.WorkRequestResponseDTO;
import com.batu.ptmk_task.entity.WorkRequest;

@Component
public class WorkRequestConverter {
    private final EmployeeConverter employeeConverter;

    public WorkRequestConverter(EmployeeConverter employeeConverter) {
        this.employeeConverter = employeeConverter;
    }

    public WorkRequestResponseDTO toWorkRequestResponseDTO(WorkRequest workRequest) {
        return new WorkRequestResponseDTO(
                workRequest.getWorkRequestId(),
                workRequest.getCreatedAt(),
                employeeConverter.toEmployeeSummaryResponseDTO(workRequest.getAuthor()),
                employeeConverter.toEmployeeSummaryResponseDTO(workRequest.getAssignee()),
                workRequest.getDescription(),
                workRequest.getDueAt(), workRequest.getStatus());
    }
}
