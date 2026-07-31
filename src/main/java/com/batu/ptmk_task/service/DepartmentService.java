package com.batu.ptmk_task.service;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.batu.ptmk_task.dto.DepartmentRequestDTO;
import com.batu.ptmk_task.dto.DepartmentResponseDTO;

public interface DepartmentService {
    DepartmentResponseDTO getDepartmentById(UUID departmentId);

    DepartmentResponseDTO createDepartment(DepartmentRequestDTO request);

    DepartmentResponseDTO updateDepartment(UUID departmentId, DepartmentRequestDTO request);

    Page<DepartmentResponseDTO> getDepartments(Pageable pageable);
}
