package com.batu.ptmk_task.service.impl;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.batu.ptmk_task.dto.ChangeWorkRequestAssigneeDTO;
import com.batu.ptmk_task.dto.ChangeWorkRequestStatusDTO;
import com.batu.ptmk_task.dto.WorkRequestCreateDTO;
import com.batu.ptmk_task.dto.WorkRequestFilter;
import com.batu.ptmk_task.dto.WorkRequestResponseDTO;
import com.batu.ptmk_task.dto.converter.WorkRequestConverter;
import com.batu.ptmk_task.entity.WorkRequest;
import com.batu.ptmk_task.exception.InvalidWorkRequestAssignmentException;
import com.batu.ptmk_task.exception.ResourceNotFoundException;
import com.batu.ptmk_task.repository.WorkRequestRepository;
import com.batu.ptmk_task.service.EmployeeService;
import com.batu.ptmk_task.service.WorkRequestService;

@Service
public class WorkRequestServiceImpl implements WorkRequestService {
    private final WorkRequestRepository workRequestRepository;
    private final EmployeeService employeeService;
    private final WorkRequestConverter workRequestConverter;

    public WorkRequestServiceImpl(WorkRequestRepository workRequestRepository, EmployeeService employeeService,
            WorkRequestConverter workRequestConverter) {
        this.workRequestRepository = workRequestRepository;
        this.employeeService = employeeService;
        this.workRequestConverter = workRequestConverter;
    }

    @Override
    @Transactional(readOnly = true)
    public WorkRequestResponseDTO getWorkRequestById(UUID workRequestId) {
        var workRequest = workRequestRepository.findById(workRequestId)
                .orElseThrow(() -> new ResourceNotFoundException("Work request not found."));

        return workRequestConverter.toWorkRequestResponseDTO(workRequest);
    }

    @Override
    @Transactional
    public WorkRequestResponseDTO createWorkRequest(WorkRequestCreateDTO request) {
        validateAssignment(request.authorId(), request.assigneeId());

        var author = employeeService.readById(request.authorId());
        var assignee = employeeService.readById(request.assigneeId());

        WorkRequest workRequest = new WorkRequest(author, assignee, request.description(), request.dueAt());
        workRequest = workRequestRepository.save(workRequest);

        return workRequestConverter.toWorkRequestResponseDTO(workRequest);
    }

    @Override
    @Transactional
    public WorkRequestResponseDTO changeWorkRequestStatus(UUID workRequestId, ChangeWorkRequestStatusDTO request) {
        var workRequest = workRequestRepository.findById(workRequestId)
                .orElseThrow(() -> new ResourceNotFoundException("Work request not found"));

        workRequest.transitionTo(request.status());

        workRequest = workRequestRepository.save(workRequest);

        return workRequestConverter.toWorkRequestResponseDTO(workRequest);
    }

    @Override
    @Transactional
    public WorkRequestResponseDTO changeWorkRequestAssignee(UUID workRequestId, ChangeWorkRequestAssigneeDTO request) {
        var workRequest = workRequestRepository.findById(workRequestId)
                .orElseThrow(() -> new ResourceNotFoundException("Work request not found"));

        validateAssignment(workRequest.getAuthor().getEmployeeId(), request.assigneeId());

        var assignee = employeeService.readById(request.assigneeId());

        workRequest.setAssignee(assignee);

        workRequest = workRequestRepository.save(workRequest);

        return workRequestConverter.toWorkRequestResponseDTO(workRequest);

    }

    @Override
    @Transactional(readOnly = true)
    public Page<WorkRequestResponseDTO> getWorkRequests(WorkRequestFilter filter, Pageable pageable) {
        return workRequestRepository
                .findAllByFilter(filter.status(), filter.assigneeId(), filter.authorDepartmentId(),
                        Boolean.TRUE.equals(filter.overdue()),
                        pageable)
                .map(workRequestConverter::toWorkRequestResponseDTO);
    }

    private void validateAssignment(UUID authorId, UUID assigneeId) {
        if (authorId.equals(assigneeId)) {
            throw new InvalidWorkRequestAssignmentException();
        }
    }
}
