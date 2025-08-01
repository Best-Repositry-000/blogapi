package com.example.demo.exception;

import com.example.demo.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalException{
    @ExceptionHandler(UserExceptionHandler.class)
   public  ResponseEntity<String> handleException(UserExceptionHandler  eX) {
        return new ResponseEntity<>(eX.getMessage(), HttpStatus.BAD_REQUEST);
    }
}
