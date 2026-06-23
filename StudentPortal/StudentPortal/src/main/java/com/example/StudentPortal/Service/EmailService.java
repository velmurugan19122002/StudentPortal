package com.example.StudentPortal.Service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendStudentCredentials(String toEmail, String username, String password) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("Your Student Portal Login Credentials");
        message.setText(
            "Hello,\n\n" +
            "Your login credentials for the Student Portal are:\n\n" +
            "Username: " + username + "\n" +
            "Password: " + password + "\n\n" +
            "Please log in and complete your registration.\n\n" +
            "Regards,\nAdmin"
        );
        mailSender.send(message);
    }
}