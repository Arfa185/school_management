package com.example.StudentManagement.controller;

import com.example.StudentManagement.dto.DepartmentRequest;
import com.example.StudentManagement.dto.DepartmentResponse;
import com.example.StudentManagement.dto.StudentResponse;
import com.example.StudentManagement.dto.TeacherResponse;
import com.example.StudentManagement.entity.Department;
import com.example.StudentManagement.entity.Teacher;
import com.example.StudentManagement.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @PostMapping("/departments")
    public DepartmentResponse createDepartment(@Valid @RequestBody DepartmentRequest request) {
        return departmentService.createDepartment(request);
    }

    @GetMapping("/departments")
    public List<DepartmentResponse> getAllDepartments() {
        return departmentService.getAllDepartments();
    }

    @GetMapping("/departments/{id}")
    public DepartmentResponse getDepartment(@PathVariable Long id) {
        return departmentService.getDepartmentById(id);
    }

    @GetMapping("/departments/{id}/teachers")
    public List<TeacherResponse> getTeachers(@PathVariable Long id) {
        return departmentService.getTeachers(id);
    }

    @GetMapping("/departments/{id}/students")
    public List<StudentResponse> getStudents(@PathVariable Long id) {
        return departmentService.getStudents(id);
    }

    @PutMapping("/departments/{id}")
    public DepartmentResponse updateDepartment(@PathVariable Long id,
                                              @Valid @RequestBody DepartmentRequest request) {
        return departmentService.updateDepartment(id, request);
    }

    @DeleteMapping("/departments/{id}")
    public String deleteDepartment(@PathVariable Long id) {
        departmentService.deleteDepartment(id);
        return "Deleted id: " + id;
    }
}
