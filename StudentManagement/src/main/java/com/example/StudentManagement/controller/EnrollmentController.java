package com.example.StudentManagement.controller;

import com.example.StudentManagement.dto.EnrollmentRequest;
import com.example.StudentManagement.dto.EnrollmentResponse;
import com.example.StudentManagement.entity.Enrollment;
import com.example.StudentManagement.service.EnrollmentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @PostMapping("/students/{studentId}/courses/{courseId}/enrollments")
    public EnrollmentResponse enroll(@PathVariable Long studentId,
                                     @PathVariable Long courseId,
                                    @Valid @RequestBody EnrollmentRequest request) {
        return enrollmentService.enroll(studentId, courseId, request);
    }

    @GetMapping("/enrollments")
    public List<EnrollmentResponse> getAllEnrollments() {
        return enrollmentService.getAllEnrollments();
    }

    @GetMapping("/enrollments/{id}")
    public EnrollmentResponse getEnrollment(@PathVariable Long id) {
        return enrollmentService.getEnrollmentById(id);
    }

    @PutMapping("/enrollments/{id}/grade")
    public EnrollmentResponse updateGrade(@PathVariable Long id,
                                        @Valid @RequestParam String grade) {
        return enrollmentService.updateGrade(id, grade);
    }

    @DeleteMapping("/enrollments/{id}")
    public String deleteEnrollment(@PathVariable Long id) {
        enrollmentService.deleteEnrollment(id);
        return "Deleted id: " + id;
    }
}