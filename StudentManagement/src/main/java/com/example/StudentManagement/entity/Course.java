package com.example.StudentManagement.entity;

import com.example.StudentManagement.BaseEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.BatchSize;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
public class Course extends BaseEntity {
    @Column(nullable = false, length = 120)
    private String title;

    @Column(nullable = false, unique = true, length = 30)
    private String code;

    @Column(nullable = false)
    private int credits;

    @OneToMany(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id")
    @BatchSize(size = 10)
    private List<Enrollment> enrollments = new ArrayList<>();

}
