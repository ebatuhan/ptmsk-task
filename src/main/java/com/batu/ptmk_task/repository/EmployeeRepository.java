package com.batu.ptmk_task.repository;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import com.batu.ptmk_task.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, UUID>{
    @Override
    @EntityGraph(attributePaths = {"department", "position"})
    Page<Employee> findAll(Pageable pageable);
}
