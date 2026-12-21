package com.example.StudentManagement.dto;

import jakarta.validation.constraints.NotBlank;

public record TeacherRequest(@NotBlank String name,@NotBlank String email,@NotBlank String subject) {}