package com.batu.ptmk_task.service;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.batu.ptmk_task.dto.PositionRequestDTO;
import com.batu.ptmk_task.dto.PositionResponseDTO;

public interface PositionService {

    PositionResponseDTO getPositionById(UUID positionId);

    PositionResponseDTO createPosition(PositionRequestDTO request);

    PositionResponseDTO updatePosition(
            UUID positionId,
            PositionRequestDTO request);

    Page<PositionResponseDTO> getPositions(Pageable pageable);
}
