package com.jobzy.dto.request;

import lombok.Data;

import java.util.List;

@Data
public class UserPreferenceRequest {
  private List<String> preferredLocations;
  private List<String> preferredJobTypes;
  private Integer minSalary;
  private Integer maxSalary;
  private Boolean remoteOnly;
  private String experienceLevel;
}
