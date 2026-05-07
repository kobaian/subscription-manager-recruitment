package com.example.subscriptionmanager.api.exception;

import java.time.Instant;

public record ApiErrorResponse(
        Instant timestamp,
        int status,
        String code,
        String message,
        String path
) {
    public static ApiErrorResponse of(Instant ts, int status, String code, String msg, String path) {
        return new ApiErrorResponse(ts, status, code, msg, path);
    }
}