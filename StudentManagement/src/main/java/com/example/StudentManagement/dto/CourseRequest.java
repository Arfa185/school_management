package com.example.StudentManagement.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record CourseRequest(@NotBlank String title,@NotBlank String code,@Positive int credits) {}
