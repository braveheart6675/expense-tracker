package com.expensetracker.api.exception;

import com.expensetracker.api.response.ApiResponse;
import com.expensetracker.domain.exception.*;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<ErrorDetail>> handleNotFound(
            ResourceNotFoundException ex,
            WebRequest request) {

        log.warn("Resource not found: {}", ex.getMessage());

        ErrorDetail errorDetail = ErrorDetail.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.NOT_FOUND.value())
                .error(HttpStatus.NOT_FOUND.getReasonPhrase())
                .message(ex.getMessage())
                .path(((ServletWebRequest) request).getRequest().getRequestURI())
                .build();

        ApiResponse<ErrorDetail> response = ApiResponse.<ErrorDetail>builder()
                .status("error")
                .message("Resource not found")
                .data(errorDetail)
                .build();

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<ApiResponse<ValidationErrorDetail>> handleValidationException(
            ValidationException ex,
            WebRequest request) {

        log.warn("Validation failed: {}", ex.getMessage());

        ValidationErrorDetail errorDetail = ValidationErrorDetail.builder()
                .timestamp(LocalDateTime.now())
                .path(((ServletWebRequest) request).getRequest().getRequestURI())
                .status(HttpStatus.UNPROCESSABLE_ENTITY.value())
                .error("Validation Failed")
                .message(ex.getMessage())
                .build();

        ApiResponse<ValidationErrorDetail> response = ApiResponse.<ValidationErrorDetail>builder()
                .status("error")
                .message("Input validation failed")
                .data(errorDetail)
                .build();

        return new ResponseEntity<>(response, HttpStatus.UNPROCESSABLE_ENTITY);
    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex,
            HttpHeaders headers,
            HttpStatusCode status,
            WebRequest request) {

        log.warn("Method argument validation failed: {}", ex.getMessage());

        Map<String, List<String>> fieldErrors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .collect(Collectors.groupingBy(
                        FieldError::getField,
                        Collectors.mapping(DefaultMessageSourceResolvable::getDefaultMessage,
                                Collectors.toList())
                ));

        ValidationErrorDetail errorDetail = ValidationErrorDetail.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.BAD_REQUEST.value())
                .error("Method Argument Validation Failed")
                .message("Invalid method arguments provided")
                .fieldErrors(fieldErrors)
                .path(((ServletWebRequest) request).getRequest().getRequestURI())
                .build();

        ApiResponse<ValidationErrorDetail> response = ApiResponse.<ValidationErrorDetail>builder()
                .status("error")
                .message("Validation failed")
                .data(errorDetail)
                .build();

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ApiResponse<ValidationErrorDetail>> handleConstraintViolation(
            ConstraintViolationException ex,
            WebRequest request) {

        log.warn("Constraint violation: {}", ex.getMessage());

        Map<String, List<String>> fieldErrors = ex.getConstraintViolations().stream()
                .collect(Collectors.groupingBy(
                        violation -> violation.getPropertyPath().toString(),
                        Collectors.mapping(violation -> violation.getMessage(),
                                Collectors.toList())
                ));

        ValidationErrorDetail errorDetail = ValidationErrorDetail.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.BAD_REQUEST.value())
                .error("Constraint Violation")
                .message("Validation constraints violated")
                .fieldErrors(fieldErrors)
                .path(((ServletWebRequest) request).getRequest().getRequestURI())
                .build();

        ApiResponse<ValidationErrorDetail> response = ApiResponse.<ValidationErrorDetail>builder()
                .status("error")
                .message("Constraint validation failed")
                .data(errorDetail)
                .build();

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<ErrorDetail>> handleAllUncaught(
            Exception ex,
            WebRequest request) {

        String requestPath = ((ServletWebRequest) request).getRequest().getRequestURI();
        log.error("Unhandled exception occurred for request: {}", requestPath, ex);

        String message = "An unexpected error occurred. Please contact support.";

        ErrorDetail errorDetail = ErrorDetail.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .error("Internal Server Error")
                .message(message)
                .path(requestPath)
                .build();

        ApiResponse<ErrorDetail> response = ApiResponse.<ErrorDetail>builder()
                .status("error")
                .message("Internal server error")
                .data(errorDetail)
                .build();

        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}