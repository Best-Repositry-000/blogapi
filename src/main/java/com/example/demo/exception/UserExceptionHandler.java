package com.example.demo.exception;

public class UserExceptionHandler extends RuntimeException {
    public UserExceptionHandler(String message) {
        super(message);
    }
}
