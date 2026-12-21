package com.example.StudentManagement.service;


import com.example.StudentManagement.dto.CourseResponse;
import com.example.StudentManagement.dto.TeacherRequest;
import com.example.StudentManagement.dto.TeacherResponse;
import com.example.StudentManagement.entity.Department;
import com.example.StudentManagement.entity.Teacher;
import com.example.StudentManagement.mapper.Mapper;
import com.example.StudentManagement.repository.TeacherRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeacherService {
    private final TeacherRepository teacherRepository;
    private final DepartmentService departmentService;
    private final Mapper mapper;

    public TeacherService(TeacherRepository teacherRepository,
                          DepartmentService departmentService, Mapper mapper) {
        this.teacherRepository = teacherRepository;
        this.departmentService = departmentService;
        this.mapper = mapper;
    }

    @Transactional
    public TeacherResponse createTeacher(Long departmentId, TeacherRequest request) {
        Department dept = departmentService.findDepartmentById(departmentId);
        Teacher saved = teacherRepository.save(mapper.toEntity(request));
        dept.getTeachers().add(saved);
        return mapper.toResponse(saved);
    }

    public List<TeacherResponse> getAllTeachers() {
        return teacherRepository.findAll().stream().map(mapper::toResponse).toList();
    }

    public Teacher findTeacherById(Long id) {
        return teacherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Teacher not found with id: " + id));
    }

    public TeacherResponse getTeacherById(Long id) {
        return mapper.toResponse(findTeacherById(id));
    }

    @Transactional
    public List<CourseResponse> getCourses(Long teacherId) {
        return findTeacherById(teacherId).getCourses().stream().map(mapper::toResponse).toList();
    }

    public TeacherResponse updateTeacher(Long id, TeacherRequest request) {
        Teacher existing = findTeacherById(id);
        existing.setName(request.name());
        existing.setEmail(request.email());
        existing.setSubject(request.subject());
        return mapper.toResponse(teacherRepository.save(existing));
    }

    public void deleteTeacher(Long id) {
        if (!teacherRepository.existsById(id)) {
            throw new RuntimeException("Teacher not found with id: " + id);
        }
        teacherRepository.deleteById(id);
    }
}