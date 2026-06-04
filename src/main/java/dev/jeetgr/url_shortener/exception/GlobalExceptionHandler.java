package dev.jeetgr.url_shortener.exception;

import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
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

        return ApiErrorResponse.of(HttpStatus.BAD_REQUEST.value(), errors);
    }

    @ExceptionHandler(EmailAlreadyExistsException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ApiErrorResponse handleEmailAlreadyExists(EmailAlreadyExistsException exception) {

        return ApiErrorResponse.of(HttpStatus.CONFLICT.value(), "email", exception.getMessage());
    }

    @ExceptionHandler(ShortUrlNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ApiErrorResponse handleShortUrlNotFound(ShortUrlNotFoundException exception) {

        return ApiErrorResponse.of(HttpStatus.NOT_FOUND.value(), "shortCode", exception.getMessage());
    }

    @ExceptionHandler(ShortUrlExpiredException.class)
    @ResponseStatus(HttpStatus.GONE)
    public ApiErrorResponse handleShortUrlExpired(ShortUrlExpiredException exception) {

        return ApiErrorResponse.of(HttpStatus.GONE.value(), "shortCode", exception.getMessage());
    }

    @ExceptionHandler(ShortUrlAccessDeniedException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public ApiErrorResponse handleShortUrlAccessDenied(ShortUrlAccessDeniedException exception) {

        return ApiErrorResponse.of(HttpStatus.FORBIDDEN.value(), "authorization", exception.getMessage());
    }

    @ExceptionHandler(ShortCodeAlreadyExistsException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ApiErrorResponse handleShortCodeAlreadyExists(ShortCodeAlreadyExistsException exception) {

        return ApiErrorResponse.of(HttpStatus.CONFLICT.value(), "shortCode", exception.getMessage());
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ApiErrorResponse handleDataIntegrityViolation(DataIntegrityViolationException exception) {

        log.error("Database constraint violation", exception);

        return ApiErrorResponse.of(HttpStatus.CONFLICT.value(), "database", "Database constraint violation");
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ApiErrorResponse handleGenericException(Exception exception) {

        log.error("Unhandled exception occurred", exception);

        return ApiErrorResponse.of(HttpStatus.INTERNAL_SERVER_ERROR.value(), "server", "Internal server error");
    }
}
