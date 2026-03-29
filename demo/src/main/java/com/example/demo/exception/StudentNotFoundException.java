package com.example.demo.exception;

public class StudentNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;  // ✅ add this

    public StudentNotFoundException(String message) {
        super(message);
    }
}