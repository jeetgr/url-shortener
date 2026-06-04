package dev.jeetgr.url_shortener.exception;

import java.time.Instant;
import java.util.Map;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class ApiErrorResponse {

    private final Instant timestamp;
    private final int status;
    private final Map<String, String> errors;

    public static ApiErrorResponse of(int status, String field, String message) {
        return new ApiErrorResponse(Instant.now(), status, Map.of(field, message));
    }

    public static ApiErrorResponse of(int status, Map<String, String> errors) {
        return new ApiErrorResponse(Instant.now(), status, errors);
    }
}
