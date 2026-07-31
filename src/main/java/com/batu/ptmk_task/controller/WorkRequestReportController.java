package com.batu.ptmk_task.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.batu.ptmk_task.dto.CompletedRequestCountByAssigneeDto;
import com.batu.ptmk_task.dto.OverdueWorkRequestCountDto;
import com.batu.ptmk_task.dto.WorkRequestCountByStatusDTO;
import com.batu.ptmk_task.service.WorkRequestReportService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/reports/work-requests")
@Tag(name = "Отчёты", description = "Отчёты по заявкам")
public class WorkRequestReportController {
    private final WorkRequestReportService reportService;

    public WorkRequestReportController(WorkRequestReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/overdue-count")
    @Operation(summary = "Получить количество просроченных заявок")
    public ResponseEntity<OverdueWorkRequestCountDto> getOverdueRequestCount() {
        return ResponseEntity.ok(reportService.getOverdueRequestCount());
    }

    @GetMapping("/counts-by-status")
    @Operation(summary = "Получить количество заявок по статусам")
    public ResponseEntity<List<WorkRequestCountByStatusDTO>> getRequestCountByStatus() {
        return ResponseEntity.ok(reportService.getRequestCountByStatus());
    }

    @GetMapping("/completed-by-assignee")
    @Operation(summary = "Получить количество выполненных заявок по исполнителям")
    public ResponseEntity<Page<CompletedRequestCountByAssigneeDto>> getCompletedRequestCountByAssignee(
            @ParameterObject @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(reportService.getCompletedRequestCountByAssignee(pageable));
    }
}
