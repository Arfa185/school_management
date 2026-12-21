package com.example.StudentManagement.service;

import com.example.StudentManagement.dto.EnrollmentRequest;
import com.example.StudentManagement.entity.Course;
import com.example.StudentManagement.entity.Enrollment;
import com.example.StudentManagement.entity.Student;
import com.example.StudentManagement.repository.EnrollmentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentService studentService;
    private final CourseService courseService;

    public EnrollmentService(EnrollmentRepository enrollmentRepository,
                             StudentService studentService,
                             CourseService courseService) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentService = studentService;
        this.courseService = courseService;
    }

    @Transactional
    public Enrollment enroll(EnrollmentRequest request) {
        Student student = studentService.getStudentById(request.studentId());
        Course course = courseService.getCourseById(request.courseId());

        Enrollment enrollment = new Enrollment();
        enrollment.setGrade(request.grade());
        enrollmentRepository.save(enrollment);

        student.getEnrollments().add(enrollment);
        course.getEnrollments().add(enrollment);
        return enrollment;
    }

    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepository.findAll();
    }

    public Enrollment getEnrollmentById(Long id) {
        return enrollmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enrollment not found with id: " + id));
    }

    public Enrollment updateGrade(Long id, String grade) {
        Enrollment existing = getEnrollmentById(id);
        existing.setGrade(grade);
        return enrollmentRepository.save(existing);
    }

    public void deleteEnrollment(Long id) {
        if (!enrollmentRepository.existsById(id)) {
            throw new RuntimeException("Enrollment not found with id: " + id);
        }
        enrollmentRepository.deleteById(id);
    }
}
