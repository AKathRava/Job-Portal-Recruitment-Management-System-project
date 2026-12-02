package com.jobportal.jobportal.exception;

public class JobAccessDeniedException extends RuntimeException {

    public JobAccessDeniedException(String message) {
        super(message);
    }
}