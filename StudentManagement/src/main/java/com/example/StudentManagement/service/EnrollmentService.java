package com.example.StudentManagement.service;

import com.example.StudentManagement.dto.EnrollmentRequest;
import com.example.StudentManagement.dto.EnrollmentResponse;
import com.example.StudentManagement.entity.Course;
import com.example.StudentManagement.entity.Enrollment;
import com.example.StudentManagement.entity.Student;
import com.example.StudentManagement.exceptions.DuplicateResourceException;
import com.example.StudentManagement.mapper.Mapper;
import com.example.StudentManagement.repository.EnrollmentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;
    private final StudentService studentService;
    private final CourseService courseService;
    private final Mapper mapper;

    public EnrollmentService(EnrollmentRepository enrollmentRepository,
                             StudentService studentService,
                             CourseService courseService, Mapper mapper) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentService = studentService;
        this.courseService = courseService;
        this.mapper = mapper;
    }
@Transactional
    public EnrollmentResponse enroll(Long studentId, Long courseId, EnrollmentRequest request) {
        Student student = studentService.findStudentById(studentId);
        Course course = courseService.findCourseById(courseId);

        if (enrollmentRepository.countByStudentAndCourse(studentId, courseId) > 0) {
            throw new DuplicateResourceException("Student already enrolled in this course");
        }

        Enrollment saved = enrollmentRepository.save(mapper.toEntity(request));
        student.getEnrollments().add(saved);
        course.getEnrollments().add(saved);
        return mapper.toResponse(saved);
    }

    public List<EnrollmentResponse> getAllEnrollments() {
        return enrollmentRepository.findAll().stream().map(mapper::toResponse).toList();
    }

    public Enrollment findEnrollmentById(Long id) {
        return enrollmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enrollment not found with id: " + id));
    }

    public EnrollmentResponse getEnrollmentById(Long id) {
        return mapper.toResponse(findEnrollmentById(id));
    }

    public EnrollmentResponse updateGrade(Long id, String grade) {
        Enrollment existing = findEnrollmentById(id);
        existing.setGrade(grade);
        return mapper.toResponse(enrollmentRepository.save(existing));
    }

    public void deleteEnrollment(Long id) {
        if (!enrollmentRepository.existsById(id)) {
            throw new RuntimeException("Enrollment not found with id: " + id);
        }
        enrollmentRepository.deleteById(id);
    }
}