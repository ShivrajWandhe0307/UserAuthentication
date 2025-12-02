package com.example.JwtSecurityProject.Exception;


import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler
{

    @ExceptionHandler(UserNotFound.class)
    public ResponseEntity<ErrorMessage> handleUserNotFound(UserNotFound ex, HttpServletRequest request)
    {
        ErrorMessage errorMessage=ErrorMessage.builder()
                .message(ex.getMessage())
                .code(HttpStatus.NOT_FOUND.value())
                .status(HttpStatus.NOT_FOUND.getReasonPhrase())
                .time(LocalDateTime.now())
                .path(request.getRequestURI())
                .build();
        return ResponseEntity.ok(errorMessage);
    }


    @ExceptionHandler(ResourceNotFound.class)
    public ResponseEntity<ErrorMessage> handleResourceNotFound(ResourceNotFound ex, HttpServletRequest request)
    {
        ErrorMessage errorMessage=ErrorMessage.builder()
                .message(ex.getMessage())
                .code(HttpStatus.NOT_FOUND.value())
                .status(HttpStatus.NOT_FOUND.getReasonPhrase())
                .time(LocalDateTime.now())
                .path(request.getRequestURI())
                .build();
        return ResponseEntity.ok(errorMessage);
    }

    @ExceptionHandler(UserAlreadyExist.class)
    public ResponseEntity<ErrorMessage> handleResourceNotFound(UserAlreadyExist ex, HttpServletRequest request)
    {
        ErrorMessage errorMessage=ErrorMessage.builder()
                .message(ex.getMessage())
                .code(HttpStatus.CONFLICT.value())
                .status(HttpStatus.CONFLICT.getReasonPhrase())
                .time(LocalDateTime.now())
                .path(request.getRequestURI())
                .build();
        return ResponseEntity.ok(errorMessage);
    }


    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<ErrorMessage> handleResourceNotFound(InvalidCredentialsException ex, HttpServletRequest request)
    {
        ErrorMessage errorMessage=ErrorMessage.builder()
                .message(ex.getMessage())
                .code(HttpStatus.UNAUTHORIZED.value())
                .status(HttpStatus.UNAUTHORIZED.getReasonPhrase())
                .time(LocalDateTime.now())
                .path(request.getRequestURI())
                .build();
        return ResponseEntity.ok(errorMessage);
    }




    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorMessage> handleRuntimeException(RuntimeException ex, HttpServletRequest request)
    {
        ErrorMessage errorMessage=ErrorMessage.builder()
                .message(ex.getMessage())
                .code(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .status(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase())
                .time(LocalDateTime.now())
                .path(request.getRequestURI())
                .build();
        return ResponseEntity.ok(errorMessage);
    }
}
