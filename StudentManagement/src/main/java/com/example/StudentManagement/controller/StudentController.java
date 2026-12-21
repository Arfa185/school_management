package com.example.StudentManagement.controller;

import com.example.StudentManagement.entity.Student;
import com.example.StudentManagement.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService studentService;
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }
    @PostMapping("/departments/{departmentId}/students")
    public Student createStudent(@PathVariable Long departmentId, @RequestBody Student student) {
        return studentService.createStudent(departmentId, student);
    }
    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }
    @PutMapping("/students/{id}")
    public Student updateStudent(@RequestBody Student student , @PathVariable Long id) {
        return studentService.updateStudent(student , id);
    }
    @DeleteMapping("/{id}")
    public String deleteById(@PathVariable Long id) {
        studentService.deleteById(id);
        return "Deleted id :" + id;
    }
}
