package dev.jeetgr.url_shortener.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.time.Instant;
import java.util.Map;

@Getter
@RequiredArgsConstructor
public class ApiErrorResponse {

    private final Instant timestamp;
    private final int status;
    private final Map<String, String> errors;
}
