package com.jobzy.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "applications")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Application {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @JsonIgnore
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "user_id", nullable = false)
  private User user;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "job_id", nullable = false)
  private Job job;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "resume_id")
  private Resume resume;

  @Column(nullable = false)
  private String status = "PENDING"; // PENDING, SUBMITTED, REVIEWING, REJECTED, ACCEPTED, WITHDRAWN

  @Column(name = "applied_at")
  @CreationTimestamp
  private LocalDateTime appliedAt;

  @Column(length = 2000)
  private String notes;

  @Column(name = "cover_letter", length = 5000)
  private String coverLetter;
}
