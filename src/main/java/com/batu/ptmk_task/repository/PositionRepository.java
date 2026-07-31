package com.batu.ptmk_task.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.batu.ptmk_task.entity.Position;

public interface PositionRepository extends JpaRepository<Position, UUID>{

}
