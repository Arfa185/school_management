package com.example.StudentManagement.controller;

import com.example.StudentManagement.dto.EnrollmentResponse;
import com.example.StudentManagement.dto.StudentRequest;
import com.example.StudentManagement.dto.StudentResponse;
import com.example.StudentManagement.entity.Student;
import com.example.StudentManagement.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/departments/{departmentId}/students")
    public StudentResponse createStudent(@PathVariable Long departmentId,
                                       @Valid @RequestBody StudentRequest request) {
        return studentService.createStudent(departmentId, request);
    }

    @GetMapping("/students")
    public List<StudentResponse> getAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/students/{id}")
    public StudentResponse getStudent(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    @GetMapping("/students/{id}/enrollments")
    public List<EnrollmentResponse> getEnrollments(@PathVariable Long id) {
        return studentService.getEnrollments(id);
    }

    @PutMapping("/students/{id}")
    public StudentResponse updateStudent(@PathVariable Long id,
                                       @Valid @RequestBody StudentRequest request) {
        return studentService.updateStudent(id, request);
    }

    @DeleteMapping("/students/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.deleteById(id);
        return "Deleted id: " + id;
    }
}
