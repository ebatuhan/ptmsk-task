package com.batu.ptmk_task.service.impl;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.batu.ptmk_task.dto.PositionRequestDTO;
import com.batu.ptmk_task.dto.PositionResponseDTO;
import com.batu.ptmk_task.dto.converter.PositionConverter;
import com.batu.ptmk_task.entity.Position;
import com.batu.ptmk_task.exception.ResourceNotFoundException;
import com.batu.ptmk_task.repository.PositionRepository;
import com.batu.ptmk_task.service.PositionService;

@Service
public class PositionServiceImpl implements PositionService {
    private final PositionRepository positionRepository;
    private final PositionConverter positionConverter;

    public PositionServiceImpl(
            PositionRepository positionRepository,
            PositionConverter positionConverter) {
        this.positionRepository = positionRepository;
        this.positionConverter = positionConverter;
    }

    @Override
    @Transactional(readOnly = true)
    public PositionResponseDTO getPositionById(UUID positionId) {
        return positionConverter.toDto(findById(positionId));
    }

    @Override
    @Transactional
    public PositionResponseDTO createPosition(PositionRequestDTO request) {
        Position position = positionConverter.toEntity(request);
        return positionConverter.toDto(positionRepository.save(position));
    }

    @Override
    @Transactional
    public PositionResponseDTO updatePosition(UUID positionId, PositionRequestDTO request) {
        Position position = findById(positionId);
        position.setName(request.name());
        return positionConverter.toDto(position);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<PositionResponseDTO> getPositions(Pageable pageable) {
        return positionRepository.findAll(pageable)
                .map(positionConverter::toDto);
    }

    private Position findById(UUID positionId) {
        return positionRepository.findById(positionId)
                .orElseThrow(() -> new ResourceNotFoundException("Position not found."));
    }
}
