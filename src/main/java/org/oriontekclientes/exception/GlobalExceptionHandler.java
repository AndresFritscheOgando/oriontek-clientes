package org.oriontekclientes.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult().getAllErrors().forEach(error -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });

        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(ClientExistsWithPhoneException.class)
    public ResponseEntity<Map<String, String>> handleClientExistsWithPhoneException(ClientExistsWithPhoneException ex) {
        log.warn("Phone number already exists: {}", ex.getMessage());
        Map<String, String> errors = new HashMap<>();

        errors.put("message", "Client already exists with this phone number");
        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(ClientNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleClientNotFoundException() {
        Map<String, String> errors = new HashMap<>();

        errors.put("message", "Client not found");

        return ResponseEntity.badRequest().body(errors);
    }
}
