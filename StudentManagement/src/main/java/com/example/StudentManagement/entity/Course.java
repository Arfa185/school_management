package com.example.StudentManagement.entity;

import com.example.StudentManagement.BaseEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
public class Course extends BaseEntity {
    private String title;
    private String code;
    private int credits;

    @OneToMany(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id")
    private List<Enrollment> enrollments = new ArrayList<>();

}
