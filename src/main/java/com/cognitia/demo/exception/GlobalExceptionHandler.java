package com.cognitia.demo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {


     @ExceptionHandler(EmployeeNotFoundException.class)
     public ResponseEntity< Map<String, String>> handleResourceNotFoundException(EmployeeNotFoundException ex) {

         Map<String, String> errorResponse = new HashMap<>();
         errorResponse.put("error", ex.getMessage());
         errorResponse.put("status", "404");
         errorResponse.put("datetime", LocalDateTime.now().toString());
         return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
     }

    @ExceptionHandler(InvalidDataExcpetion.class)
    public ResponseEntity< Map<String, String>> handleInvalidData(InvalidDataExcpetion ex) {

        Map<String, String> errorResponse = new HashMap<>();
        errorResponse.put("error", ex.getMessage());
        errorResponse.put("status", "400");
        errorResponse.put("datetime", java.time.LocalDateTime.now().toString());
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errorResponse = new HashMap<>();
        errorResponse.put("error", "Validation failed");
        errorResponse.put("status", "400");
        errorResponse.put("datetime", LocalDateTime.now().toString());
        ex.getBindingResult().getFieldErrors().forEach(error ->
            errorResponse.put(error.getField(), error.getDefaultMessage()));
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

}
