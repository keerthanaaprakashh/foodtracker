package com.example.foodtracker;

import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler
{
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<String> handleValidationError(ConstraintViolationException e)
    {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(e.getConstraintViolations().iterator().next().getMessage());
    }
}
