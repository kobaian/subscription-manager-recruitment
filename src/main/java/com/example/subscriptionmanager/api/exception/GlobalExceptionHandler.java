package com.example.subscriptionmanager.api.exception;

import com.example.subscriptionmanager.domain.exception.BusinessRuleViolationException;
import com.example.subscriptionmanager.domain.exception.NotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ApiErrorResponse notFound(NotFoundException ex, HttpServletRequest req) {
        return ApiErrorResponse.of(Instant.now(), 404, "NOT_FOUND", ex.getMessage(), req.getRequestURI());
    }

    @ExceptionHandler(BusinessRuleViolationException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ApiErrorResponse ruleViolation(BusinessRuleViolationException ex, HttpServletRequest req) {
        return ApiErrorResponse.of(Instant.now(), 409, "BUSINESS_RULE_VIOLATION", ex.getMessage(), req.getRequestURI());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiErrorResponse validation(MethodArgumentNotValidException ex, HttpServletRequest req) {
        String details = ex.getBindingResult().getFieldErrors().stream()
                .map(e -> e.getField() + ": " + e.getDefaultMessage())
                .collect(Collectors.joining(", "));
        return ApiErrorResponse.of(Instant.now(), 400, "VALIDATION_ERROR", details, req.getRequestURI());
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ApiErrorResponse unknown(Exception ex, HttpServletRequest req) {
        return ApiErrorResponse.of(Instant.now(), 500, "INTERNAL_ERROR", "Unexpected error", req.getRequestURI());
    }
}