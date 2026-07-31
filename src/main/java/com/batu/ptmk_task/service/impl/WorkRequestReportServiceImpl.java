package com.batu.ptmk_task.service.impl;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.batu.ptmk_task.dto.CompletedRequestCountByAssigneeDto;
import com.batu.ptmk_task.dto.OverdueWorkRequestCountDto;
import com.batu.ptmk_task.dto.WorkRequestCountByStatusDTO;
import com.batu.ptmk_task.dto.converter.EmployeeConverter;
import com.batu.ptmk_task.entity.RequestStatus;
import com.batu.ptmk_task.repository.WorkRequestRepository;
import com.batu.ptmk_task.service.WorkRequestReportService;

@Service
@Transactional(readOnly = true)
public class WorkRequestReportServiceImpl implements WorkRequestReportService {
    private final WorkRequestRepository workRequestRepository;
    private final EmployeeConverter employeeConverter;

    public WorkRequestReportServiceImpl(
            WorkRequestRepository workRequestRepository,
            EmployeeConverter employeeConverter) {
        this.workRequestRepository = workRequestRepository;
        this.employeeConverter = employeeConverter;
    }

    @Override
    public OverdueWorkRequestCountDto getOverdueRequestCount() {
        Long count = workRequestRepository.countOverdueRequests().getCount();
        return new OverdueWorkRequestCountDto(count);
    }

    @Override
    public List<WorkRequestCountByStatusDTO> getRequestCountByStatus() {
        var counts = new EnumMap<RequestStatus, Long>(RequestStatus.class);

        workRequestRepository.countGroupedByStatus()
                .forEach(projection -> counts.put(projection.getStatus(), projection.getCount()));

        return Arrays.stream(RequestStatus.values())
                .map(status -> new WorkRequestCountByStatusDTO(status, counts.getOrDefault(status, 0L)))
                .toList();
    }

    @Override
    public Page<CompletedRequestCountByAssigneeDto> getCompletedRequestCountByAssignee(Pageable pageable) {
        return workRequestRepository.findCompletedRequestCountsByAssignee(pageable)
                .map(projection -> new CompletedRequestCountByAssigneeDto(
                        employeeConverter.toEmployeeSummaryResponseDTO(projection.getEmployee()),
                        projection.getCount()));
    }
}
