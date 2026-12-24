package com.example.StudentManagement.mapper;

import com.example.StudentManagement.dto.*;
import com.example.StudentManagement.entity.*;
import org.springframework.stereotype.Component;

@Component
public class Mapper {

    public DepartmentResponse toResponse(Department d) {
        return new DepartmentResponse(d.getId(), d.getName(), d.getHodName());
    }
    public Department toEntity(DepartmentRequest r) {
        Department d = new Department();
        d.setName(r.name());
        d.setHodName(r.hodName());
        return d;
    }


    public TeacherResponse toResponse(Teacher t) {
        return new TeacherResponse(t.getId(), t.getName(), t.getEmail(), t.getSubject());
    }
    public Teacher toEntity(TeacherRequest r) {
        Teacher t = new Teacher();
        t.setName(r.name());
        t.setEmail(r.email());
        t.setSubject(r.subject());
        return t;
    }

    public StudentResponse toResponse(Student s) {
        return new StudentResponse(s.getId(), s.getName(), s.getEmail(), s.getRollNo());
    }
    public Student toEntity(StudentRequest r) {
        Student s = new Student();
        s.setName(r.name());
        s.setEmail(r.email());
        s.setRollNo(r.rollNo());
        return s;
    }

    public CourseResponse toResponse(Course c) {
        return new CourseResponse(c.getId(), c.getTitle(), c.getCode(), c.getCredits());
    }
    public Course toEntity(CourseRequest r) {
        Course c = new Course();
        c.setTitle(r.title());
        c.setCode(r.code());
        c.setCredits(r.credits());
        return c;
    }

    public EnrollmentResponse toResponse(Enrollment e) {
        return new EnrollmentResponse(e.getId(), e.getGrade());
    }
    public Enrollment toEntity(EnrollmentRequest r) {
        Enrollment e = new Enrollment();
        e.setGrade(r.grade());
        return e;
    }
}
