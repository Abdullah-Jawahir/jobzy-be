package com.jobzy.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "user_preferences")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserPreference {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @JsonIgnore
  @OneToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "user_id", nullable = false, unique = true)
  private User user;

  @ElementCollection
  @CollectionTable(name = "preferred_locations", joinColumns = @JoinColumn(name = "preference_id"))
  @Column(name = "location")
  private List<String> preferredLocations = new ArrayList<>();

  @ElementCollection
  @CollectionTable(name = "preferred_job_types", joinColumns = @JoinColumn(name = "preference_id"))
  @Column(name = "job_type")
  private List<String> preferredJobTypes = new ArrayList<>();

  @Column(name = "min_salary")
  private Integer minSalary;

  @Column(name = "max_salary")
  private Integer maxSalary;

  @Column(name = "remote_only")
  private Boolean remoteOnly = false;

  @Column(name = "experience_level")
  private String experienceLevel;
}
