package com.example.StudentManagement.controller;

import com.example.StudentManagement.entity.Department;
import com.example.StudentManagement.entity.Teacher;
import com.example.StudentManagement.service.DepartmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// controller/DepartmentController.java
@RestController
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }
    @GetMapping("/{id}/teachers")
    public List<Teacher> getTeachers(@PathVariable Long id) {
        return departmentService.getDepartmentById(id).getTeachers();
    }

    @PostMapping
    public Department createDepartment(@RequestBody Department department) {
        return departmentService.createDepartment(department);
    }

    @GetMapping
    public List<Department> getAllDepartments() {
        return departmentService.getAllDepartments();
    }

    @GetMapping("/{id}")
    public Department getDepartmentById(@PathVariable Long id) {
        return departmentService.getDepartmentById(id);
    }

    @PutMapping("/{id}")
    public Department updateDepartment(@PathVariable Long id, @RequestBody Department department) {
        return departmentService.updateDepartment(id, department);
    }

    @DeleteMapping("/{id}")
    public String deleteDepartment(@PathVariable Long id) {
        departmentService.deleteDepartment(id);
        return "Deleted id: " + id;
    }
}
