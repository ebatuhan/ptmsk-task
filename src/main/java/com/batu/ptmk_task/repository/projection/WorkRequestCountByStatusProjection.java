package com.batu.ptmk_task.repository.projection;

import com.batu.ptmk_task.entity.RequestStatus;

public interface WorkRequestCountByStatusProjection {
    RequestStatus getStatus();
    Long getCount();
}
