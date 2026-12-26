package com.example.StudentManagement.service;

import com.example.StudentManagement.dto.EnrollmentResponse;
import com.example.StudentManagement.dto.StudentRequest;
import com.example.StudentManagement.dto.StudentResponse;
import com.example.StudentManagement.entity.Department;
import com.example.StudentManagement.entity.Student;
import com.example.StudentManagement.exceptions.DuplicateResourceException;
import com.example.StudentManagement.mapper.Mapper;
import com.example.StudentManagement.repository.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    private final DepartmentService departmentService;
    private final Mapper mapper;

    public StudentService(StudentRepository studentRepository,
                          DepartmentService departmentService, Mapper mapper) {
        this.studentRepository = studentRepository;
        this.departmentService = departmentService;
        this.mapper = mapper;
    }

    @Transactional
    public StudentResponse createStudent(Long departmentId, StudentRequest request) {
        Department dept = departmentService.findDepartmentById(departmentId);
        if (studentRepository.existsByEmail(request.email())) {
            throw new DuplicateResourceException("Email already exists: " + request.email());
        }
        Student saved = studentRepository.save(mapper.toEntity(request));
        dept.getStudents().add(saved);
        return mapper.toResponse(saved);
    }

    public Page<StudentResponse> getAllStudents(Pageable pageable) {
        return studentRepository.findAll(pageable).map(mapper::toResponse);
    }

    public Student findStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }

    public StudentResponse getStudentById(Long id) {
        return mapper.toResponse(findStudentById(id));
    }

    @Transactional
    public List<EnrollmentResponse> getEnrollments(Long studentId) {
        return findStudentById(studentId).getEnrollments().stream().map(mapper::toResponse).toList();
    }

    public StudentResponse updateStudent(Long id, StudentRequest request) {
        Student existing = findStudentById(id);
        existing.setName(request.name());
        existing.setEmail(request.email());
        existing.setRollNo(request.rollNo());
        return mapper.toResponse(studentRepository.save(existing));
    }

    public void deleteById(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new RuntimeException("Student not found with id: " + id);
        }
        studentRepository.deleteById(id);
    }
}