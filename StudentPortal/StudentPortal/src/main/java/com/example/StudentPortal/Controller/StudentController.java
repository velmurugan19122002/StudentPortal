package com.example.StudentPortal.Controller;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.example.StudentPortal.Entity.Student;
import com.example.StudentPortal.Service.StudentService;

@Controller
@RequestMapping("/student")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    private Long currentStudentId(HttpSession session) {
        return (Long) session.getAttribute("studentId");
    }

    @GetMapping("/register")
    public String registerForm(HttpSession session, Model model) {
        Long studentId = currentStudentId(session);
        if (studentId == null) return "redirect:/student/login";

        model.addAttribute("student", new Student());
        return "student-register";
    }

    @PostMapping("/register")
    public String registerSubmit(@Valid @ModelAttribute("student") Student formData,
                                  BindingResult result,
                                  HttpSession session,
                                  Model model) {
        Long studentId = currentStudentId(session);
        if (studentId == null) return "redirect:/student/login";

        if (result.hasErrors()) {
            return "student-register";
        }

        studentService.submitRegistration(studentId, formData);
        return "redirect:/student/view";
    }

    @GetMapping("/view")
    public String viewProfile(HttpSession session, Model model) {
        Long studentId = currentStudentId(session);
        if (studentId == null) return "redirect:/student/login";

        Student student = studentService.getById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Student not found"));

        if (!student.isRegistered()) {
            return "redirect:/student/register";
        }

        model.addAttribute("student", student);
        return "student-view";
    }
}
