package com.example.StudentPortal.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.StudentPortal.Entity.Admin;

import java.util.Optional;

public interface AdminRepository extends JpaRepository<Admin, Long> {
    Optional<Admin> findByUsernameAndPassword(String username, String password);
}