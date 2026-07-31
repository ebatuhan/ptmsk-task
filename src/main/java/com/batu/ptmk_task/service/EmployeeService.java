package com.batu.ptmk_task.service;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.batu.ptmk_task.dto.EmployeeRequestDTO;
import com.batu.ptmk_task.dto.EmployeeSummaryResponseDTO;
import com.batu.ptmk_task.entity.Employee;

public interface EmployeeService {
    Employee readById(UUID employeeId);

    EmployeeSummaryResponseDTO getEmployeeById(UUID employeeId);

    EmployeeSummaryResponseDTO createEmployee(EmployeeRequestDTO request);

    EmployeeSummaryResponseDTO updateEmployee(UUID employeeId, EmployeeRequestDTO request);

    Page<EmployeeSummaryResponseDTO> getEmployees(Pageable pageable);
}
