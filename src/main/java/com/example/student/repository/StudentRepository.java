package com.example.student.repository;

import com.example.student.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Find student by email
    Optional<Student> findByEmail(String email);

    // Find all students above certain age
    List<Student> findByAgeGreaterThan(int age);

    // Custom JPQL query to find by name
    @Query("SELECT s FROM Student s WHERE s.name = :name")
    List<Student> findByNameCustom(@Param("name") String name);
}
