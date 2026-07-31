package com.batu.ptmk_task.dto;

import com.batu.ptmk_task.entity.RequestStatus;

public record WorkRequestCountByStatusDTO(
    RequestStatus status,
    Long  count
) {}
