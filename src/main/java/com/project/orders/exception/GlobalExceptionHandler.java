package com.project.orders.exception;

import com.project.orders.model.dto.ResponseEntityDTO;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ResponseEntityDTO<String>> handleValidationException(MethodArgumentNotValidException ex) {

        String errorMsg = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(err -> err.getField() + ": " + err.getDefaultMessage())
                .reduce((s1, s2) -> s1 + "; " + s2)
                .orElse("Validation failed");

        ResponseEntityDTO<String> response = new ResponseEntityDTO<>(400, "Validation failed: " + errorMsg, null);

        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ResponseEntityDTO<String>> handleRuntimeException(RuntimeException ex, HttpServletRequest request) {

        ResponseEntityDTO<String> response = new ResponseEntityDTO<>(401, ex.getMessage(), null);
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ResponseEntityDTO<String>> handleException(Exception ex, HttpServletRequest request) {
        System.out.println("Unexpected exception at [" + request.getServletPath() + "]: " + ex.getMessage());

        ResponseEntityDTO<String> response = new ResponseEntityDTO<>(500, "Internal server error", null);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}
