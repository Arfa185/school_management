package com.example.StudentManagement.controller;


import com.example.StudentManagement.dto.CourseRequest;
import com.example.StudentManagement.dto.CourseResponse;
import com.example.StudentManagement.entity.Course;
import com.example.StudentManagement.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @PostMapping("/teachers/{teacherId}/courses")
    public CourseResponse createCourse(@PathVariable Long teacherId,
                                      @Valid @RequestBody CourseRequest request) {
        return courseService.createCourse(teacherId, request);
    }

    @GetMapping("/courses")
    public List<CourseResponse> getAllCourses() {
        return courseService.getAllCourses();
    }

    @GetMapping("/courses/{id}")
    public CourseResponse getCourse(@PathVariable Long id) {
        return courseService.getCourseById(id);
    }

    @PutMapping("/courses/{id}")
    public CourseResponse updateCourse(@PathVariable Long id,
                                       @Valid @RequestBody CourseRequest request) {
        return courseService.updateCourse(id, request);
    }

    @DeleteMapping("/courses/{id}")
    public String deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return "Deleted id: " + id;
    }
}