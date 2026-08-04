package com.example.demo.exceptions;

// This class only defines a new exception type. It does not tell Spring what to do
// when that exception is thrown.

// ResourceNotFoundException simply tells us "A new kind of error exists."
// @ExceptionHandler tells "If this kind of error occurs, handle it like this."

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
