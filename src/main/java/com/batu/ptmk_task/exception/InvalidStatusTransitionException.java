package com.batu.ptmk_task.exception;

import com.batu.ptmk_task.entity.RequestStatus;

public class InvalidStatusTransitionException extends RuntimeException {

    private final RequestStatus currentStatus;
    private final RequestStatus targetStatus;

    public InvalidStatusTransitionException(
            RequestStatus currentStatus,
            RequestStatus targetStatus
    ) {
        super("Cannot transition request from %s to %s"
                .formatted(currentStatus, targetStatus));

        this.currentStatus = currentStatus;
        this.targetStatus = targetStatus;
    }

    public RequestStatus getCurrentStatus() {
        return currentStatus;
    }

    public RequestStatus getTargetStatus() {
        return targetStatus;
    }
}