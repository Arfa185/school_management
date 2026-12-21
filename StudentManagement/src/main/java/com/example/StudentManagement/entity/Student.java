package com.example.StudentManagement.entity;

import com.example.StudentManagement.BaseEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class Student extends BaseEntity {

        private String name;
        private String email;
        private String rollNo;

        @OneToMany(fetch = FetchType.LAZY)
        @JoinColumn(name = "student_id")
        private List<Enrollment> enrollments = new ArrayList<>();

}

