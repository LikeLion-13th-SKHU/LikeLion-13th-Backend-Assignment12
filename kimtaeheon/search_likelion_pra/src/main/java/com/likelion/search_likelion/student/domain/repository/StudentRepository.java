package com.likelion.search_likelion.student.domain.repository;

import com.likelion.search_likelion.student.domain.Major;
import com.likelion.search_likelion.student.domain.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface StudentRepository extends JpaRepository<Student, Long> {

    @Query("SELECT s FROM Student s WHERE " +
            "(:keyword IS NULL OR s.name LIKE %:keyword%) AND " +
            "(:major IS NULL OR s.major = :major)")
    Page<Student> searchStudents(@Param("keyword") String keyword, @Param("major") Major major, Pageable pageable);
}
