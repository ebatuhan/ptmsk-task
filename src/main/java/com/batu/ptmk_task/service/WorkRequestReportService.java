package com.batu.ptmk_task.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.batu.ptmk_task.dto.CompletedRequestCountByAssigneeDto;
import com.batu.ptmk_task.dto.OverdueWorkRequestCountDto;
import com.batu.ptmk_task.dto.WorkRequestCountByStatusDTO;

public interface WorkRequestReportService {
    OverdueWorkRequestCountDto getOverdueRequestCount();

    List<WorkRequestCountByStatusDTO> getRequestCountByStatus();

    Page<CompletedRequestCountByAssigneeDto> getCompletedRequestCountByAssignee(Pageable pageable);
}
