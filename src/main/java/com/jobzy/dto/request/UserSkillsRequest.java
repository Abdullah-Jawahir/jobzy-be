package com.jobzy.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserSkillsRequest {
  private List<SkillData> skills;

  @Data
  @NoArgsConstructor
  @AllArgsConstructor
  public static class SkillData {
    private String skillName;
    private String proficiencyLevel;
  }
}
