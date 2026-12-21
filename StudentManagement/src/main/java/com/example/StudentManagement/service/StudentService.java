package com.example.StudentManagement.service;

import com.example.StudentManagement.entity.Department;
import com.example.StudentManagement.entity.Student;
import com.example.StudentManagement.repository.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    private final DepartmentService departmentService;
    public StudentService(StudentRepository studentRepository, DepartmentService departmentService) {
        this.studentRepository = studentRepository;
        this.departmentService = departmentService;
    }
    @Transactional
    public Student createStudent(Long departmentId, Student student) {
        Department dept = departmentService.getDepartmentById(departmentId);
        if (studentRepository.existsByEmail(student.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }
        Student saved = studentRepository.save(student);
        dept.getStudents().add(saved);
        return saved;
    }


    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Id does not exist"));
    }

    public Student updateStudent(Student updatedStudent , Long id) {
       if(!studentRepository.existsById(id)) {
           throw new RuntimeException("Student rollNo does not exist");
       }
        Student existing = getStudentById(id);

        existing.setName(updatedStudent.getName());
        existing.setEmail(updatedStudent.getEmail());
        existing.setRollNo(updatedStudent.getRollNo());

        return studentRepository.save(existing);

    }

    public void deleteById(Long id) {
        if(!studentRepository.existsById(id)) {
            throw new RuntimeException("Id does not exist");
        }
        studentRepository.deleteById(id);
    }
}
