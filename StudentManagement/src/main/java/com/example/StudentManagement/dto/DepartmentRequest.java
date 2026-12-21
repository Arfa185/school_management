package com.example.StudentManagement.dto;

import jakarta.validation.constraints.NotBlank;

public record DepartmentRequest(@NotBlank(message = "Name is required") String name,
                                @NotBlank(message = "HOD name is required") String hodName) {
}
