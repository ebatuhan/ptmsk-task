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

import com.batu.ptmk_task.dto.PositionRequestDTO;
import com.batu.ptmk_task.dto.PositionResponseDTO;
import com.batu.ptmk_task.service.PositionService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/positions")
@Tag(name = "Должности", description = "Справочник должностей")
public class PositionController {
    private final PositionService positionService;

    public PositionController(PositionService positionService) {
        this.positionService = positionService;
    }

    @GetMapping("/{positionId}")
    @Operation(summary = "Получить должность по идентификатору")
    public ResponseEntity<PositionResponseDTO> getPositionById(
            @PathVariable UUID positionId) {
        return ResponseEntity.ok(positionService.getPositionById(positionId));
    }

    @PostMapping
    @Operation(summary = "Создать должность")
    public ResponseEntity<PositionResponseDTO> createPosition(
            @Valid @RequestBody PositionRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(positionService.createPosition(request));
    }

    @PutMapping("/{positionId}")
    @Operation(summary = "Изменить должность")
    public ResponseEntity<PositionResponseDTO> updatePosition(
            @PathVariable UUID positionId,
            @Valid @RequestBody PositionRequestDTO request) {
        return ResponseEntity.ok(positionService.updatePosition(positionId, request));
    }

    @GetMapping
    @Operation(summary = "Получить список должностей")
    public ResponseEntity<Page<PositionResponseDTO>> getPositions(
            @ParameterObject @PageableDefault(size = 20, sort = "name") Pageable pageable) {
        return ResponseEntity.ok(positionService.getPositions(pageable));
    }
}
