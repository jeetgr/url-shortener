package dev.jeetgr.url_shortener.exception;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiErrorResponse handleValidationException(MethodArgumentNotValidException exception) {

        Map<String, String> errors = new HashMap<>();

        exception
                .getBindingResult()
                .getFieldErrors()
                .forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));

        return new ApiErrorResponse(Instant.now(), HttpStatus.BAD_REQUEST.value(), errors);
    }

    @ExceptionHandler(EmailAlreadyExistsException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ApiErrorResponse handleEmailAlreadyExists(EmailAlreadyExistsException exception) {

        Map<String, String> errors = new HashMap<>();

        errors.put("email", exception.getMessage());

        return new ApiErrorResponse(Instant.now(), HttpStatus.CONFLICT.value(), errors);
    }

    @ExceptionHandler(ShortUrlNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ApiErrorResponse handleShortUrlNotFound(ShortUrlNotFoundException exception) {

        Map<String, String> errors = new HashMap<>();

        errors.put("shortCode", exception.getMessage());

        return new ApiErrorResponse(Instant.now(), HttpStatus.NOT_FOUND.value(), errors);
    }

    @ExceptionHandler(ShortUrlExpiredException.class)
    @ResponseStatus(HttpStatus.GONE)
    public ApiErrorResponse handleShortUrlExpired(ShortUrlExpiredException exception) {

        Map<String, String> errors = new HashMap<>();

        errors.put("shortCode", exception.getMessage());

        return new ApiErrorResponse(Instant.now(), HttpStatus.GONE.value(), errors);
    }

    @ExceptionHandler(ShortUrlAccessDeniedException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public ApiErrorResponse handleShortUrlAccessDenied(ShortUrlAccessDeniedException exception) {

        Map<String, String> errors = new HashMap<>();

        errors.put("authorization", exception.getMessage());

        return new ApiErrorResponse(Instant.now(), HttpStatus.FORBIDDEN.value(), errors);
    }

    @ExceptionHandler(ShortCodeAlreadyExistsException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ApiErrorResponse handleShortCodeAlreadyExists(
            ShortCodeAlreadyExistsException exception) {

        Map<String, String> errors = new HashMap<>();

        errors.put("shortCode", exception.getMessage());

        return new ApiErrorResponse(
                Instant.now(),
                HttpStatus.CONFLICT.value(),
                errors);
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ApiErrorResponse handleGenericException(Exception exception) {

        log.error("Unhandled exception occurred", exception);

        Map<String, String> errors = new HashMap<>();

        errors.put("server", "Internal server error");

        return new ApiErrorResponse(
                Instant.now(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                errors);
    }
}
