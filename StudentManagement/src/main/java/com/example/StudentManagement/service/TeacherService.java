package com.example.StudentManagement.service;


import com.example.StudentManagement.entity.Department;
import com.example.StudentManagement.entity.Teacher;
import com.example.StudentManagement.repository.TeacherRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeacherService {

    private final TeacherRepository teacherRepository;
    private final DepartmentService departmentService;
    public TeacherService(TeacherRepository teacherRepository, DepartmentService departmentService) {
        this.teacherRepository = teacherRepository;
        this.departmentService = departmentService;
    }

    @Transactional
    public Teacher createTeacher(Long departmentId, Teacher teacher) {
        Department dept = departmentService.getDepartmentById(departmentId);
        Teacher saved = teacherRepository.save(teacher);
        dept.getTeachers().add(saved);
        return saved;
    }

    public List<Teacher> getAllTeachers() {
        return teacherRepository.findAll();
    }

    public Teacher getTeacherById(Long id) {
        return teacherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Teacher not found with id: " + id));
    }

    public Teacher updateTeacher(Long id, Teacher updatedTeacher) {
        Teacher existing = getTeacherById(id);
        existing.setName(updatedTeacher.getName());
        existing.setEmail(updatedTeacher.getEmail());
        existing.setSubject(updatedTeacher.getSubject());
        return teacherRepository.save(existing);
    }

    public void deleteTeacher(Long id) {
        if (!teacherRepository.existsById(id)) {
            throw new RuntimeException("Teacher not found with id: " + id);
        }
        teacherRepository.deleteById(id);
    }
}