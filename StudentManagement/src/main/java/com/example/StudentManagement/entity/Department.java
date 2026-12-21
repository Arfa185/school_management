package com.example.StudentManagement.entity;

import com.example.StudentManagement.BaseEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.apache.logging.log4j.util.Lazy;
import org.hibernate.annotations.BatchSize;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
public class Department extends BaseEntity {
    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @Column(nullable = false, length = 100)
    private String hodName;

    @OneToMany(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    @BatchSize(size = 10)
    private List<Teacher> teachers = new ArrayList<>();

    @OneToMany(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    @BatchSize(size = 10)
    private List<Student> students = new ArrayList<>();

}
