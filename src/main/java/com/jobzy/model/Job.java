package com.jobzy.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "jobs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Job {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String title;

  @Column(nullable = false)
  private String company;

  private String location;

  @Column(name = "job_type")
  private String type; // Full-time, Part-time, Contract, Remote

  private String salary;

  @Column(length = 5000)
  private String description;

  @Column(length = 3000)
  private String requirements;

  @Column(name = "posted_at")
  private LocalDateTime postedAt;

  @Column(name = "expires_at")
  private LocalDateTime expiresAt;

  @Column(name = "is_active")
  private Boolean isActive = true;

  @Column(name = "experience_level")
  private String experienceLevel; // Entry, Mid, Senior, Lead

  @Column(name = "company_logo_url")
  private String companyLogoUrl;

  @Column(name = "apply_url")
  private String applyUrl;

  @OneToMany(mappedBy = "job", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<JobSkill> skills = new ArrayList<>();

  @OneToMany(mappedBy = "job", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<Application> applications = new ArrayList<>();

  @CreationTimestamp
  @Column(name = "created_at", updatable = false)
  private LocalDateTime createdAt;

  @UpdateTimestamp
  @Column(name = "updated_at")
  private LocalDateTime updatedAt;
}
