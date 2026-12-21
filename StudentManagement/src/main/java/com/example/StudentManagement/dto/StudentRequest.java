package com.example.StudentManagement.dto;

import jakarta.validation.constraints.NotBlank;

public record StudentRequest(@NotBlank String name,@NotBlank String email,@NotBlank String rollNo) {}
