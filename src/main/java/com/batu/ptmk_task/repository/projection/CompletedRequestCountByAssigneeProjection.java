package com.batu.ptmk_task.repository.projection;

import com.batu.ptmk_task.entity.Employee;

public interface CompletedRequestCountByAssigneeProjection {
    Employee getEmployee();

    long getCount();
}