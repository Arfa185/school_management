package com.example.StudentManagement.exceptions;

import java.time.LocalDateTime;
import java.util.Map;

public record ValidationErrorResponse(int status, String error,
                                      Map<String, String> fieldErrors,
                                      LocalDateTime timestamp) {}
