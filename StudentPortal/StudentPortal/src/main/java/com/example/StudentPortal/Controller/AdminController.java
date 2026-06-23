package com.example.StudentPortal.Controller;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.StudentPortal.Entity.Student;
import com.example.StudentPortal.Service.AdminService;
import com.example.StudentPortal.Service.EmailService;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;
    private final EmailService emailService;

    private boolean notLoggedIn(HttpSession session) {
        return session.getAttribute("adminId") == null;
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        if (notLoggedIn(session)) return "redirect:/admin/login";
        model.addAttribute("students", adminService.getAllStudents());
        return "admin-dashboard";
    }

    @PostMapping("/student/send-credentials")
    public String sendCredentials(HttpSession session,
                                   @RequestParam String email,
                                   @RequestParam String username,
                                   @RequestParam String password,
                                   Model model) {
        if (notLoggedIn(session)) return "redirect:/admin/login";
        emailService.sendStudentCredentials(email, username, password);
        model.addAttribute("students", adminService.getAllStudents());
        model.addAttribute("success", "Credentials sent to " + email);
        return "admin-dashboard";
    }

    @GetMapping("/student/add")
    public String addStudentForm(HttpSession session, Model model) {
        if (notLoggedIn(session)) return "redirect:/admin/login";
        model.addAttribute("student", new Student());
        return "admin-add-student";
    }

    @PostMapping("/student/add")
    public String addStudentSubmit(HttpSession session,
                                    @RequestParam String username,
                                    @RequestParam String password,
                                    Model model) {
        if (notLoggedIn(session)) return "redirect:/admin/login";
        if (adminService.usernameExists(username)) {
            model.addAttribute("error", "Username already exists. Choose another.");
            return "admin-add-student";
        }
        adminService.addStudent(username, password);
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/student/edit/{id}")
    public String editStudentForm(@PathVariable Long id, HttpSession session, Model model) {
        if (notLoggedIn(session)) return "redirect:/admin/login";
        model.addAttribute("student", adminService.getStudentById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found")));
        return "admin-edit-student";
    }

    @PostMapping("/student/edit/{id}")
    public String editStudentSubmit(@PathVariable Long id,
                                     @RequestParam String username,
                                     @RequestParam String password,
                                     @RequestParam(required = false) String name,
                                     @RequestParam(required = false) String dob,
                                     @RequestParam(required = false) String gender,
                                     @RequestParam(required = false) String place,
                                     @RequestParam(required = false) String email,
                                     @RequestParam(required = false) String phone,
                                     HttpSession session) {
        if (notLoggedIn(session)) return "redirect:/admin/login";
        adminService.updateStudent(id, username, password, name, dob, gender, place, email, phone);
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/student/delete/{id}")
    public String deleteStudent(@PathVariable Long id, HttpSession session) {
        if (notLoggedIn(session)) return "redirect:/admin/login";
        adminService.deleteStudent(id);
        return "redirect:/admin/dashboard";
    }
}
