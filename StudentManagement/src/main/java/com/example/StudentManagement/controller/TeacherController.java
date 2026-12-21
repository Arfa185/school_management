package com.example.StudentManagement.controller;

import com.example.StudentManagement.dto.CourseResponse;
import com.example.StudentManagement.dto.TeacherRequest;
import com.example.StudentManagement.dto.TeacherResponse;
import com.example.StudentManagement.entity.Teacher;
import com.example.StudentManagement.service.TeacherService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TeacherController {

    private final TeacherService teacherService;

    public TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    @PostMapping("/departments/{departmentId}/teachers")
    public TeacherResponse createTeacher(@PathVariable Long departmentId,
                                         @Valid @RequestBody TeacherRequest request) {
        return teacherService.createTeacher(departmentId, request);
    }

    @GetMapping("/teachers")
    public List<TeacherResponse> getAllTeachers() {
        return teacherService.getAllTeachers();
    }

    @GetMapping("/teachers/{id}")
    public TeacherResponse getTeacher(@PathVariable Long id) {
        return teacherService.getTeacherById(id);
    }

    @GetMapping("/teachers/{id}/courses")
    public List<CourseResponse> getCourses(@PathVariable Long id) {
        return teacherService.getCourses(id);
    }

    @PutMapping("/teachers/{id}")
    public TeacherResponse updateTeacher(@PathVariable Long id,
                                       @Valid @RequestBody TeacherRequest request) {
        return teacherService.updateTeacher(id, request);
    }

    @DeleteMapping("/teachers/{id}")
    public String deleteTeacher(@PathVariable Long id) {
        teacherService.deleteTeacher(id);
        return "Deleted id: " + id;
    }
}