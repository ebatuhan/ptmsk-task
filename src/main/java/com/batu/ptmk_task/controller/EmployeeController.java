package com.batu.ptmk_task.controller;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.batu.ptmk_task.dto.EmployeeRequestDTO;
import com.batu.ptmk_task.dto.EmployeeSummaryResponseDTO;
import com.batu.ptmk_task.service.EmployeeService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/employee")
@Tag(name = "Сотрудники", description = "Справочник сотрудников")
public class EmployeeController {
    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/{employeeId}")
    @Operation(summary = "Получить сотрудника по идентификатору")
    public ResponseEntity<EmployeeSummaryResponseDTO> getEmployeeById(@PathVariable UUID employeeId) {
        return ResponseEntity.ok(employeeService.getEmployeeById(employeeId));
    }

    @PostMapping
    @Operation(summary = "Создать сотрудника")
    public ResponseEntity<EmployeeSummaryResponseDTO> createEmployee(
            @Valid @RequestBody EmployeeRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(employeeService.createEmployee(request));
    }

    @PutMapping("/{employeeId}")
    @Operation(summary = "Изменить сотрудника")
    public ResponseEntity<EmployeeSummaryResponseDTO> updateEmployee(
            @PathVariable UUID employeeId,
            @Valid @RequestBody EmployeeRequestDTO request) {
        return ResponseEntity.ok(employeeService.updateEmployee(employeeId, request));
    }

    @GetMapping
    @Operation(summary = "Получить список сотрудников")
    public ResponseEntity<Page<EmployeeSummaryResponseDTO>> getEmployees(
            @ParameterObject @PageableDefault(size = 20, sort = {"lastName", "firstName"}) Pageable pageable) {
        return ResponseEntity.ok(employeeService.getEmployees(pageable));
    }
}
