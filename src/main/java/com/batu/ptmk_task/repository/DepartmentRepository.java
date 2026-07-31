package com.batu.ptmk_task.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.batu.ptmk_task.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, UUID>{

}
