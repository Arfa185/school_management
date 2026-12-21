package com.example.StudentManagement.dto;

public record EnrollmentRequest(Long studentId, Long courseId, String grade) {
}
