package com.example.StudentPortal;


import java.awt.Desktop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class StudentPortalApplication {

	@SuppressWarnings("deprecation")
	public static void main(String[] args) {
		SpringApplication.run(StudentPortalApplication.class, args);
		
		System.out.println("Desktop supported? " + Desktop.isDesktopSupported());
		try {
			Runtime.getRuntime().exec("rundll32 url.dll,FileProtocolHandler http://localhost:8080");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
