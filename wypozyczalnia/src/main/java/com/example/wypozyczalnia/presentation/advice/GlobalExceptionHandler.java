package com.example.wypozyczalnia.presentation.advice;

import com.example.wypozyczalnia.domain.exception.CarAlreadyRentedException;
import com.example.wypozyczalnia.domain.exception.CarNotFoundException;
import com.example.wypozyczalnia.domain.exception.ClientNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CarAlreadyRentedException.class)
    public ResponseEntity<Map<String, Object>> handleCarAlreadyRented(CarAlreadyRentedException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(err("CAR_ALREADY_RENTED", ex.getMessage()));
    }

    @ExceptionHandler({CarNotFoundException.class, ClientNotFoundException.class})
    public ResponseEntity<Map<String, Object>> handleNotFound(RuntimeException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(err("NOT_FOUND", ex.getMessage()));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>> handleBadRequest(IllegalArgumentException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err("BAD_REQUEST", ex.getMessage()));
    }

    private Map<String, Object> err(String code, String message) {
        return Map.of("timestamp", Instant.now().toString(), "code", code, "message", message);
    }
}