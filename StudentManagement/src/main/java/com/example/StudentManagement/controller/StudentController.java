package com.example.StudentManagement.controller;

import com.example.StudentManagement.dto.EnrollmentResponse;
import com.example.StudentManagement.dto.StudentRequest;
import com.example.StudentManagement.dto.StudentResponse;
import com.example.StudentManagement.entity.Student;
import com.example.StudentManagement.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/departments/{departmentId}/students")
    public ResponseEntity<StudentResponse> createStudent(@PathVariable Long departmentId,
                                                         @Valid @RequestBody StudentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(studentService.createStudent(departmentId, request));
    }

    @GetMapping("/students")
    public ResponseEntity<Page<StudentResponse>> getAllStudents(@PageableDefault(size = 10) Pageable pageable) {
        return ResponseEntity.ok(studentService.getAllStudents(pageable));
    }

    @GetMapping("/students/{id}")
    public ResponseEntity<StudentResponse> getStudent(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    @GetMapping("/students/{id}/enrollments")
    public ResponseEntity<List<EnrollmentResponse>> getEnrollments(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getEnrollments(id));
    }

    @PutMapping("/students/{id}")
    public ResponseEntity<StudentResponse> updateStudent(@PathVariable Long id,
                                                         @Valid @RequestBody StudentRequest request) {
        return ResponseEntity.ok(studentService.updateStudent(id, request));
    }

    @DeleteMapping("/students/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}