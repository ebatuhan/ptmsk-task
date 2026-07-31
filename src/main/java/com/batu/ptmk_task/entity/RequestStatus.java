package com.batu.ptmk_task.entity;

public enum RequestStatus {
    NEW,
    IN_PROGRESS,
    COMPLETED;

    public boolean canTransitionTo(RequestStatus target) {
        if (target == null)
            return false;

        return switch (this) {
            case NEW -> target == IN_PROGRESS;
            case IN_PROGRESS -> target == COMPLETED;
            case COMPLETED -> false;
        };

    }
}
