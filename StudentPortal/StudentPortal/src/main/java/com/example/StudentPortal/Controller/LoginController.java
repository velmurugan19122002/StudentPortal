package com.example.StudentPortal.Controller;


import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.StudentPortal.Entity.Admin;
import com.example.StudentPortal.Entity.Student;
import com.example.StudentPortal.Service.AdminService;
import com.example.StudentPortal.Service.StudentService;

import java.util.Optional;

@Controller
@RequiredArgsConstructor
public class LoginController {

    private final AdminService adminService;
    private final StudentService studentService;

    @GetMapping("/")
    public String home() {
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String loginChooser() {
        return "login";
    }

    @GetMapping("/admin/login")
    public String adminLoginPage() {
        return "admin-login";
    }

    @PostMapping("/admin/login")
    public String adminLoginSubmit(@RequestParam String username,
                                    @RequestParam String password,
                                    HttpSession session,
                                    Model model) {
        Optional<Admin> admin = adminService.validateLogin(username, password);
        if (admin.isPresent()) {
            session.setAttribute("adminId", admin.get().getId());
            session.setAttribute("adminUsername", admin.get().getUsername());
            return "redirect:/admin/dashboard";
        }
        model.addAttribute("error", "Invalid admin username or password");
        return "admin-login";
    }

    @GetMapping("/student/login")
    public String studentLoginPage() {
        return "student-login";
    }

    @PostMapping("/student/login")
    public String studentLoginSubmit(@RequestParam String username,
                                      @RequestParam String password,
                                      HttpSession session,
                                      Model model) {
        Optional<Student> student = studentService.validateLogin(username, password);
        if (student.isPresent()) {
            session.setAttribute("studentId", student.get().getId());
            session.setAttribute("studentUsername", student.get().getUsername());

            if (student.get().isRegistered()) {
                return "redirect:/student/view";
            }
            return "redirect:/student/register";
        }
        model.addAttribute("error", "Invalid student username or password");
        return "student-login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
