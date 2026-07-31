package com.batu.ptmk_task.service;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.batu.ptmk_task.dto.ChangeWorkRequestAssigneeDTO;
import com.batu.ptmk_task.dto.ChangeWorkRequestStatusDTO;
import com.batu.ptmk_task.dto.WorkRequestCreateDTO;
import com.batu.ptmk_task.dto.WorkRequestFilter;
import com.batu.ptmk_task.dto.WorkRequestResponseDTO;

public interface WorkRequestService {
    WorkRequestResponseDTO getWorkRequestById(UUID workRequestId);

    WorkRequestResponseDTO createWorkRequest(WorkRequestCreateDTO request);

    WorkRequestResponseDTO changeWorkRequestStatus(UUID workRequestId, ChangeWorkRequestStatusDTO request);

    WorkRequestResponseDTO changeWorkRequestAssignee(UUID workRequestId, ChangeWorkRequestAssigneeDTO request);

    Page<WorkRequestResponseDTO> getWorkRequests(WorkRequestFilter filter, Pageable pageable);
}
