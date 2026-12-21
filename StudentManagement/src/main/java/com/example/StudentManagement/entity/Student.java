package com.example.StudentManagement.entity;

import com.example.StudentManagement.BaseEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.BatchSize;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class Student extends BaseEntity {

        @Column(nullable = false, length = 100)
        private String name;

        @Column(nullable = false, unique = true, length = 120)
        private String email;

        @Column(nullable = false, unique = true, length = 40)
        private String rollNo;

        @OneToMany(fetch = FetchType.LAZY)
        @JoinColumn(name = "student_id")
        @BatchSize(size = 10)
        private List<Enrollment> enrollments = new ArrayList<>();
}


