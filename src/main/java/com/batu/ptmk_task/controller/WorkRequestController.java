package com.batu.ptmk_task.controller;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.batu.ptmk_task.dto.ChangeWorkRequestAssigneeDTO;
import com.batu.ptmk_task.dto.ChangeWorkRequestStatusDTO;
import com.batu.ptmk_task.dto.WorkRequestCreateDTO;
import com.batu.ptmk_task.dto.WorkRequestFilter;
import com.batu.ptmk_task.dto.WorkRequestResponseDTO;
import com.batu.ptmk_task.service.WorkRequestService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/work_request")
@Tag(name = "Заявки", description = "Создание и обработка заявок сотрудников")
public class WorkRequestController {
    private final WorkRequestService workRequestService;

    public WorkRequestController(WorkRequestService workRequestService) {
        this.workRequestService = workRequestService;
    }

    @GetMapping("/{workRequestId}")
    @Operation(summary = "Получить заявку по номеру")
    public ResponseEntity<WorkRequestResponseDTO> getWorkRequestById(@PathVariable UUID workRequestId) {
        return ResponseEntity.ok(workRequestService.getWorkRequestById(workRequestId));
    }

    @PostMapping
    @Operation(summary = "Создать заявку")
    public ResponseEntity<WorkRequestResponseDTO> createWorkRequest(@Valid @RequestBody WorkRequestCreateDTO request) {
        return ResponseEntity.ok(workRequestService.createWorkRequest(request));
    }

    @PatchMapping("/{workRequestId}/status")
    @Operation(summary = "Изменить статус заявки")
    public ResponseEntity<WorkRequestResponseDTO> changeWorkRequestStatus(@PathVariable UUID workRequestId,
            @Valid @RequestBody ChangeWorkRequestStatusDTO request) {
        return ResponseEntity.ok(workRequestService.changeWorkRequestStatus(workRequestId, request));
    }

    @PatchMapping("/{workRequestId}/assignee")
    @Operation(summary = "Изменить исполнителя заявки")
    public ResponseEntity<WorkRequestResponseDTO> changeWorkRequestAssignee(@PathVariable UUID workRequestId,
            @Valid @RequestBody ChangeWorkRequestAssigneeDTO request) {
        return ResponseEntity.ok(workRequestService.changeWorkRequestAssignee(workRequestId, request));
    }

    @GetMapping
    @Operation(summary = "Получить список заявок")
    public ResponseEntity<Page<WorkRequestResponseDTO>> getWorkRequests(
            @ParameterObject @ModelAttribute WorkRequestFilter filter,
            @ParameterObject @PageableDefault(size = 20, sort = "createdAt") Pageable pageable) {
        return ResponseEntity.ok(
                workRequestService.getWorkRequests(filter, pageable));
    }

}
