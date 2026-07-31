package com.batu.ptmk_task.service.impl;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.batu.ptmk_task.dto.DepartmentRequestDTO;
import com.batu.ptmk_task.dto.DepartmentResponseDTO;
import com.batu.ptmk_task.dto.converter.DepartmentConverter;
import com.batu.ptmk_task.entity.Department;
import com.batu.ptmk_task.exception.ResourceNotFoundException;
import com.batu.ptmk_task.repository.DepartmentRepository;
import com.batu.ptmk_task.service.DepartmentService;

@Service
public class DepartmentServiceImpl implements DepartmentService {
    private final DepartmentRepository departmentRepository;
    private final DepartmentConverter departmentConverter;

    public DepartmentServiceImpl(
            DepartmentRepository departmentRepository,
            DepartmentConverter departmentConverter) {
        this.departmentRepository = departmentRepository;
        this.departmentConverter = departmentConverter;
    }

    @Override
    @Transactional(readOnly = true)
    public DepartmentResponseDTO getDepartmentById(UUID departmentId) {
        return departmentConverter.toDto(findById(departmentId));
    }

    @Override
    @Transactional
    public DepartmentResponseDTO createDepartment(DepartmentRequestDTO request) {
        Department department = departmentConverter.toEntity(request);
        return departmentConverter.toDto(departmentRepository.save(department));
    }

    @Override
    @Transactional
    public DepartmentResponseDTO updateDepartment(UUID departmentId, DepartmentRequestDTO request) {
        Department department = findById(departmentId);
        department.setName(request.name());
        return departmentConverter.toDto(department);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<DepartmentResponseDTO> getDepartments(Pageable pageable) {
        return departmentRepository.findAll(pageable)
                .map(departmentConverter::toDto);
    }

    private Department findById(UUID departmentId) {
        return departmentRepository.findById(departmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found."));
    }
}
