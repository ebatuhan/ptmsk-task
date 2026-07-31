package com.batu.ptmk_task.dto.converter;

import org.springframework.stereotype.Component;

import com.batu.ptmk_task.dto.DepartmentRequestDTO;
import com.batu.ptmk_task.dto.DepartmentResponseDTO;
import com.batu.ptmk_task.entity.Department;

@Component
public class DepartmentConverter {
    public DepartmentResponseDTO toDto(Department entity) {
        return new DepartmentResponseDTO(entity.getDepartmentId(), entity.getName());
    }

    public Department toEntity(DepartmentRequestDTO requestDTO) {
        return new Department(requestDTO.name());
    }
}
