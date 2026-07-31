package com.batu.ptmk_task.service.impl;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.batu.ptmk_task.dto.EmployeeRequestDTO;
import com.batu.ptmk_task.dto.EmployeeSummaryResponseDTO;
import com.batu.ptmk_task.dto.converter.EmployeeConverter;
import com.batu.ptmk_task.entity.Department;
import com.batu.ptmk_task.entity.Employee;
import com.batu.ptmk_task.entity.Position;
import com.batu.ptmk_task.exception.ResourceNotFoundException;
import com.batu.ptmk_task.repository.DepartmentRepository;
import com.batu.ptmk_task.repository.EmployeeRepository;
import com.batu.ptmk_task.repository.PositionRepository;
import com.batu.ptmk_task.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final PositionRepository positionRepository;
    private final EmployeeConverter employeeConverter;

    public EmployeeServiceImpl(
            EmployeeRepository employeeRepository,
            DepartmentRepository departmentRepository,
            PositionRepository positionRepository,
            EmployeeConverter employeeConverter) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
        this.positionRepository = positionRepository;
        this.employeeConverter = employeeConverter;
    }

    @Override
    @Transactional(readOnly = true)
    public Employee readById(UUID employeeId) {
        return findEmployeeById(employeeId);
    }

    @Override
    @Transactional(readOnly = true)
    public EmployeeSummaryResponseDTO getEmployeeById(UUID employeeId) {
        return employeeConverter.toEmployeeSummaryResponseDTO(findEmployeeById(employeeId));
    }

    @Override
    @Transactional
    public EmployeeSummaryResponseDTO createEmployee(EmployeeRequestDTO request) {
        Employee employee = new Employee(
                request.firstName(),
                request.lastName(),
                request.middleName(),
                findDepartmentById(request.departmentId()),
                findPositionById(request.positionId()));

        return employeeConverter.toEmployeeSummaryResponseDTO(employeeRepository.save(employee));
    }

    @Override
    @Transactional
    public EmployeeSummaryResponseDTO updateEmployee(UUID employeeId, EmployeeRequestDTO request) {
        Employee employee = findEmployeeById(employeeId);
        employee.setFirstName(request.firstName());
        employee.setLastName(request.lastName());
        employee.setMiddleName(request.middleName());
        employee.setDepartment(findDepartmentById(request.departmentId()));
        employee.setPosition(findPositionById(request.positionId()));

        return employeeConverter.toEmployeeSummaryResponseDTO(employee);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EmployeeSummaryResponseDTO> getEmployees(Pageable pageable) {
        return employeeRepository.findAll(pageable)
                .map(employeeConverter::toEmployeeSummaryResponseDTO);
    }

    private Employee findEmployeeById(UUID employeeId) {
        return employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found."));
    }

    private Department findDepartmentById(UUID departmentId) {
        return departmentRepository.findById(departmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found."));
    }

    private Position findPositionById(UUID positionId) {
        return positionRepository.findById(positionId)
                .orElseThrow(() -> new ResourceNotFoundException("Position not found."));
    }
}
