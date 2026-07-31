package com.batu.ptmk_task.exception;

public class InvalidWorkRequestAssignmentException extends RuntimeException {

    public InvalidWorkRequestAssignmentException() {
        super("Author and assignee must be different employees.");
    }
}
