package com.example.StudentPortal.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.StudentPortal.Entity.Student;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByUsernameAndPassword(String username, String password);

    Optional<Student> findByUsername(String username);

    boolean existsByUsername(String username);
}
