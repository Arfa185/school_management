package com.example.StudentManagement.exceptions;

import java.time.LocalDateTime;

public class ErrorResponse extends RuntimeException{
    public ErrorResponse(String message) {
        super(message);
    }

    public ErrorResponse(int value, String reasonPhrase, String message, LocalDateTime now) {
    }
}
