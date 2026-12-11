package org.oriontekclientes.exception;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.oriontekclientes.common.api.ApiError;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleValidationExceptions(MethodArgumentNotValidException ex,
                                                               HttpServletRequest request) {
        Map<String, String> fieldErrors = new LinkedHashMap<>();
        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            fieldErrors.putIfAbsent(error.getField(), error.getDefaultMessage());
        }

        return build(HttpStatus.BAD_REQUEST, "Validation failed", request, fieldErrors);
    }

    @ExceptionHandler(ClientExistsWithPhoneException.class)
    public ResponseEntity<ApiError> handleClientExistsWithPhoneException(ClientExistsWithPhoneException ex,
                                                                         HttpServletRequest request) {
        log.warn("Phone number already exists: {}", ex.getMessage());

        return build(HttpStatus.BAD_REQUEST,
                "Client already exists with this phone number",
                request,
                Map.of());
    }

    @ExceptionHandler(ClientNotFoundException.class)
    public ResponseEntity<ApiError> handleClientNotFoundException(HttpServletRequest request) {
        return build(HttpStatus.NOT_FOUND,
                "Client not found",
                request,
                Map.of());
    }

    private ResponseEntity<ApiError> build(HttpStatus status, String message, HttpServletRequest request,
                                           Map<String, String> fieldErrors) {
        ApiError body = new ApiError(status.value(),
                status.getReasonPhrase(),
                message,
                request.getRequestURI(),
                fieldErrors, Instant.now());

        return ResponseEntity.status(status).body(body);
    }
}
