package com.example.StudentManagement.controller;

import com.example.StudentManagement.dto.EnrollmentRequest;
import com.example.StudentManagement.entity.Enrollment;
import com.example.StudentManagement.service.EnrollmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// controller/EnrollmentController.java
@RestController
@RequestMapping("/enrollments")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @PostMapping
    public Enrollment enroll(@RequestBody EnrollmentRequest request) {
        return enrollmentService.enroll(request);
    }

    @GetMapping
    public List<Enrollment> getAllEnrollments() {
        return enrollmentService.getAllEnrollments();
    }

    @GetMapping("/{id}")
    public Enrollment getEnrollmentById(@PathVariable Long id) {
        return enrollmentService.getEnrollmentById(id);
    }

    @PutMapping("/{id}/grade")
    public Enrollment updateGrade(@PathVariable Long id, @RequestParam String grade) {
        return enrollmentService.updateGrade(id, grade);
    }

    @DeleteMapping("/{id}")
    public String deleteEnrollment(@PathVariable Long id) {
        enrollmentService.deleteEnrollment(id);
        return "Deleted id: " + id;
    }
}