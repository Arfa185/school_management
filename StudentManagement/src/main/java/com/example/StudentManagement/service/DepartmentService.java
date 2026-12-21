package com.example.StudentManagement.service;

import com.example.StudentManagement.dto.DepartmentRequest;
import com.example.StudentManagement.dto.DepartmentResponse;
import com.example.StudentManagement.dto.StudentResponse;
import com.example.StudentManagement.dto.TeacherResponse;
import com.example.StudentManagement.entity.Department;
import com.example.StudentManagement.mapper.Mapper;
import com.example.StudentManagement.repository.DepartmentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {
    private final DepartmentRepository departmentRepository;
    private final Mapper mapper;

    public DepartmentService(DepartmentRepository departmentRepository, Mapper mapper) {
        this.departmentRepository = departmentRepository;
        this.mapper = mapper;
    }

    public DepartmentResponse createDepartment(DepartmentRequest request) {
        return mapper.toResponse(departmentRepository.save(mapper.toEntity(request)));
    }

    public List<DepartmentResponse> getAllDepartments() {
        return departmentRepository.findAll().stream().map(mapper::toResponse).toList();
    }

    public Department findDepartmentById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + id));
    }

    public DepartmentResponse getDepartmentById(Long id) {
        return mapper.toResponse(findDepartmentById(id));
    }


    @Transactional
    public List<TeacherResponse> getTeachers(Long departmentId) {
        return findDepartmentById(departmentId).getTeachers().stream().map(mapper::toResponse).toList();
    }

    @Transactional
    public List<StudentResponse> getStudents(Long departmentId) {
        return findDepartmentById(departmentId).getStudents().stream().map(mapper::toResponse).toList();
    }

    public DepartmentResponse updateDepartment(Long id, DepartmentRequest request) {
        Department existing = findDepartmentById(id);
        existing.setName(request.name());
        existing.setHodName(request.hodName());
        return mapper.toResponse(departmentRepository.save(existing));
    }

    public void deleteDepartment(Long id) {
        if (!departmentRepository.existsById(id)) {
            throw new RuntimeException("Department not found with id: " + id);
        }
        departmentRepository.deleteById(id);
    }
}
