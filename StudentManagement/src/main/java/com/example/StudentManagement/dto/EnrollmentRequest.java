package com.example.StudentManagement.dto;

import jakarta.validation.constraints.NotBlank;

public record EnrollmentRequest(@NotBlank String grade) {}
