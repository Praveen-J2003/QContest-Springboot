package com.qcontest.qcontestapp.exception;

public class QuestionNotFoundException extends RuntimeException {
    
    public QuestionNotFoundException(String message) {
        super(message);
    }
    
    public QuestionNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}