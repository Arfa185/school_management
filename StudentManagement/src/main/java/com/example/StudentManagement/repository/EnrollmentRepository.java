package com.example.StudentManagement.repository;

import com.example.StudentManagement.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    @Query(value = "select count(*) from enrollment where student_id = :studentId and course_id = :courseId",
            nativeQuery = true)
    long countByStudentAndCourse(@Param("studentId") Long studentId,
                                 @Param("courseId") Long courseId);
}
