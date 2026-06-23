package com.example.StudentPortal.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.example.StudentPortal.Entity.Admin;
import com.example.StudentPortal.Entity.Student;
import com.example.StudentPortal.Repository.AdminRepository;
import com.example.StudentPortal.Repository.StudentRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final AdminRepository adminRepository;
    private final StudentRepository studentRepository;

    public Optional<Admin> validateLogin(String username, String password) {
        return adminRepository.findByUsernameAndPassword(username, password);
    }

    public Student addStudent(String username, String password) {
        Student student = new Student();
        student.setUsername(username);
        student.setPassword(password);
        student.setRegistered(false);
        return studentRepository.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    public Student updateStudent(Long id, String username, String password,
                                  String name, String dob, String gender,
                                  String place, String email, String phone) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + id));
        student.setUsername(username);
        student.setPassword(password);
        student.setName(name);
        student.setDob(dob);
        student.setGender(gender);
        student.setPlace(place);
        student.setEmail(email);
        student.setPhone(phone);
        return studentRepository.save(student);
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    public boolean usernameExists(String username) {
        return studentRepository.existsByUsername(username);
    }
}
