package com.example.StudentManagement.controller;

import com.example.StudentManagement.dto.DepartmentRequest;
import com.example.StudentManagement.dto.DepartmentResponse;
import com.example.StudentManagement.dto.StudentResponse;
import com.example.StudentManagement.dto.TeacherResponse;
import com.example.StudentManagement.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @PostMapping("/departments")
    public ResponseEntity<DepartmentResponse> createDepartment(@Valid @RequestBody DepartmentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(departmentService.createDepartment(request));
    }

    @GetMapping("/departments")
    public ResponseEntity<List<DepartmentResponse>> getAllDepartments() {
        return ResponseEntity.ok(departmentService.getAllDepartments());
    }

    @GetMapping("/departments/{id}")
    public ResponseEntity<DepartmentResponse> getDepartment(@PathVariable Long id) {
        return ResponseEntity.ok(departmentService.getDepartmentById(id));
    }



    @GetMapping("/departments/{id}/teachers")
    public ResponseEntity<List<TeacherResponse>> getTeachers(@PathVariable Long id) {
        return ResponseEntity.ok(departmentService.getTeachers(id));
    }

    @GetMapping("/departments/{id}/students")
    public ResponseEntity<List<StudentResponse>> getStudents(@PathVariable Long id) {
        return ResponseEntity.ok(departmentService.getStudents(id));
    }

    @PutMapping("/departments/{id}")
    public ResponseEntity<DepartmentResponse> updateDepartment(@PathVariable Long id,
                                                               @Valid @RequestBody DepartmentRequest request) {
        return ResponseEntity.ok(departmentService.updateDepartment(id, request));
    }

    @DeleteMapping("/departments/{id}")
    public ResponseEntity<Void> deleteDepartment(@PathVariable Long id) {
        departmentService.deleteDepartment(id);
        return ResponseEntity.noContent().build();
    }
}

