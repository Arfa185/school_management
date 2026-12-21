package com.example.StudentManagement.service;

import com.example.StudentManagement.dto.CourseRequest;
import com.example.StudentManagement.dto.CourseResponse;
import com.example.StudentManagement.entity.Course;
import com.example.StudentManagement.entity.Teacher;
import com.example.StudentManagement.mapper.Mapper;
import com.example.StudentManagement.repository.CourseRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    private final CourseRepository courseRepository;
    private final TeacherService teacherService;
    private final Mapper mapper;

    public CourseService(CourseRepository courseRepository,
                         TeacherService teacherService, Mapper mapper) {
        this.courseRepository = courseRepository;
        this.teacherService = teacherService;
        this.mapper = mapper;
    }

    @Transactional
    public CourseResponse createCourse(Long teacherId, CourseRequest request) {
        Teacher teacher = teacherService.findTeacherById(teacherId);
        Course saved = courseRepository.save(mapper.toEntity(request));
        teacher.getCourses().add(saved);
        return mapper.toResponse(saved);
    }

    public List<CourseResponse> getAllCourses() {
        return courseRepository.findAll().stream().map(mapper::toResponse).toList();
    }

    public Course findCourseById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + id));
    }

    public CourseResponse getCourseById(Long id) {
        return mapper.toResponse(findCourseById(id));
    }

    public CourseResponse updateCourse(Long id, CourseRequest request) {
        Course existing = findCourseById(id);
        existing.setTitle(request.title());
        existing.setCode(request.code());
        existing.setCredits(request.credits());
        return mapper.toResponse(courseRepository.save(existing));
    }

    public void deleteCourse(Long id) {
        if (!courseRepository.existsById(id)) {
            throw new RuntimeException("Course not found with id: " + id);
        }
        courseRepository.deleteById(id);
    }
}