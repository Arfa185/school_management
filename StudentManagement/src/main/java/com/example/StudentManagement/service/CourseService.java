package com.example.StudentManagement.service;

import com.example.StudentManagement.entity.Course;
import com.example.StudentManagement.entity.Teacher;
import com.example.StudentManagement.repository.CourseRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final TeacherService teacherService;

    public CourseService(CourseRepository courseRepository,
                         TeacherService teacherService) {
        this.courseRepository = courseRepository;
        this.teacherService = teacherService;
    }

    @Transactional
    public Course createCourse(Long teacherId, Course course) {
        Teacher teacher = teacherService.getTeacherById(teacherId);
        Course saved = courseRepository.save(course);
        teacher.getCourses().add(saved);
        return saved;
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Course getCourseById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + id));
    }

    public Course updateCourse(Long id, Course updatedCourse) {
        Course existing = getCourseById(id);
        existing.setTitle(updatedCourse.getTitle());
        existing.setCode(updatedCourse.getCode());
        existing.setCredits(updatedCourse.getCredits());
        return courseRepository.save(existing);
    }

    public void deleteCourse(Long id) {
        if (!courseRepository.existsById(id)) {
            throw new RuntimeException("Course not found with id: " + id);
        }
        courseRepository.deleteById(id);
    }
}
