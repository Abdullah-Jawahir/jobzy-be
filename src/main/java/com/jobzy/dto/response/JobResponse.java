package com.jobzy.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class JobResponse {
  private Long id;
  private String title;
  private String company;
  private String location;
  private String type;
  private String salary;
  private String description;
  private String requirements;
  private List<String> skills;
  private LocalDateTime postedAt;
  private String experienceLevel;
  private Integer fitScore;
}
