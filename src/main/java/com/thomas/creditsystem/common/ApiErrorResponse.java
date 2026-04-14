package com.thomas.creditsystem.common;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;

public record ApiErrorResponse(
        String message,
        List<String> errors,
        int status,
        OffsetDateTime timestamp
) {
    public static ApiErrorResponse of(String message, int status) {
        return new ApiErrorResponse(
                message,
                null,
                status,
                OffsetDateTime.now(ZoneOffset.UTC)
        );
    }

    public static ApiErrorResponse of(String message, List<String> errors, int status) {
        return new ApiErrorResponse(
                message,
                errors,
                status,
                OffsetDateTime.now(ZoneOffset.UTC)
        );
    }



}
