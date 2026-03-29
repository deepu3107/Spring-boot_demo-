package com.example.demo.exception;

import com.example.dto.ApiResponse;  // ✅ ADD THIS
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(StudentNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ApiResponse<Object> handleStudentNotFound(StudentNotFoundException ex) {

        return new ApiResponse<>(
                "error",
                ex.getMessage(),
                null
        );
    }
}