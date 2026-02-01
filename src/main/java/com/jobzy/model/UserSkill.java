package com.jobzy.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "user_skills")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserSkill {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @JsonIgnore
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "user_id", nullable = false)
  private User user;

  @Column(name = "skill_name", nullable = false)
  private String skillName;

  @Column(name = "proficiency_level")
  private String proficiencyLevel; // Beginner, Intermediate, Advanced, Expert

  public UserSkill(User user, String skillName, String proficiencyLevel) {
    this.user = user;
    this.skillName = skillName;
    this.proficiencyLevel = proficiencyLevel;
  }
}
