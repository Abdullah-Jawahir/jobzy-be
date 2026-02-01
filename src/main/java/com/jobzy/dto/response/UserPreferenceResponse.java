package com.jobzy.dto.response;

import com.jobzy.model.UserSkill;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserPreferenceResponse {
  private Long id;
  private List<String> preferredLocations;
  private List<String> preferredJobTypes;
  private Integer minSalary;
  private Integer maxSalary;
  private Boolean remoteOnly;
  private String experienceLevel;
  private List<UserSkill> skills;
}
