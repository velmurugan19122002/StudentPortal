package com.example.StudentPortal.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "student")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    
    @Column(name = "full_name")
    private String name;

   
    @Column(name = "dob")
    private String dob;

    private String gender;

    private String place;

    @Email(message = "Invalid mail id")
    private String email;

    @Pattern(regexp = "^[0-9]{10}$", message = "Invalid number")
    private String phone;
    
    @Column(nullable = false)
    private boolean registered = false;
}