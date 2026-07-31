package com.batu.ptmk_task.dto.converter;

import org.springframework.stereotype.Component;

import com.batu.ptmk_task.dto.PositionRequestDTO;
import com.batu.ptmk_task.dto.PositionResponseDTO;
import com.batu.ptmk_task.entity.Position;

@Component
public class PositionConverter {
    public PositionResponseDTO toDto(Position entity) {
        return new PositionResponseDTO(entity.getPositionId(), entity.getName());
    }

    public Position toEntity(PositionRequestDTO requestDTO) {
        return new Position(requestDTO.name());
    }
}
