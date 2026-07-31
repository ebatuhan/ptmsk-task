package com.batu.ptmk_task.dto.converter;

import org.springframework.stereotype.Component;

import com.batu.ptmk_task.dto.EmployeeSummaryResponseDTO;
import com.batu.ptmk_task.entity.Employee;

@Component
public class EmployeeConverter {
    public EmployeeSummaryResponseDTO toEmployeeSummaryResponseDTO(Employee entity){
        return new EmployeeSummaryResponseDTO(
                entity.getEmployeeId(),
                entity.getFirstName(),
                entity.getLastName(),
                entity.getMiddleName(),
                entity.getDepartment().getDepartmentId(),
                entity.getDepartment().getName(),
                entity.getPosition().getPositionId(),
                entity.getPosition().getName()
        );
    }
}
