package com.example.StudentPortal.Service;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import com.example.StudentPortal.Entity.Student;
import com.example.StudentPortal.Repository.StudentRepository;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;

    public Optional<Student> validateLogin(String username, String password) {
        return studentRepository.findByUsernameAndPassword(username, password);
    }

    public Student submitRegistration(Long studentId, Student formData) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + studentId));

        student.setName(formData.getName());
        student.setDob(formData.getDob());
        student.setGender(formData.getGender());
        student.setPlace(formData.getPlace());
        student.setEmail(formData.getEmail());
        student.setPhone(formData.getPhone());
        student.setRegistered(true);

        return studentRepository.save(student);
    }

    public Optional<Student> getById(Long id) {
        return studentRepository.findById(id);
    }
}