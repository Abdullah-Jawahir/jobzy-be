package com.jobzy;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JobzyApplication {

  public static void main(String[] args) {
    SpringApplication.run(JobzyApplication.class, args);
    System.out.println("\n=================================");
    System.out.println("🚀 JobZy Backend is running!");
    System.out.println("📍 API: http://localhost:8080");
    System.out.println("💾 H2 Console: http://localhost:8080/h2-console");
    System.out.println("=================================\n");
  }
}
