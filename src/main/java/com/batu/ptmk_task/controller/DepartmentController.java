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

import com.batu.ptmk_task.dto.DepartmentRequestDTO;
import com.batu.ptmk_task.dto.DepartmentResponseDTO;
import com.batu.ptmk_task.service.DepartmentService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/departments")
@Tag(name = "Подразделения", description = "Справочник подразделений")
public class DepartmentController {
    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @GetMapping("/{departmentId}")
    @Operation(summary = "Получить подразделение по идентификатору")
    public ResponseEntity<DepartmentResponseDTO> getDepartmentById(
            @PathVariable UUID departmentId) {
        return ResponseEntity.ok(departmentService.getDepartmentById(departmentId));
    }

    @PostMapping
    @Operation(summary = "Создать подразделение")
    public ResponseEntity<DepartmentResponseDTO> createDepartment(
            @Valid @RequestBody DepartmentRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(departmentService.createDepartment(request));
    }

    @PutMapping("/{departmentId}")
    @Operation(summary = "Изменить подразделение")
    public ResponseEntity<DepartmentResponseDTO> updateDepartment(
            @PathVariable UUID departmentId,
            @Valid @RequestBody DepartmentRequestDTO request) {
        return ResponseEntity.ok(departmentService.updateDepartment(departmentId, request));
    }

    @GetMapping
    @Operation(summary = "Получить список подразделений")
    public ResponseEntity<Page<DepartmentResponseDTO>> getDepartments(
            @ParameterObject @PageableDefault(size = 20, sort = "name") Pageable pageable) {
        return ResponseEntity.ok(departmentService.getDepartments(pageable));
    }
}
