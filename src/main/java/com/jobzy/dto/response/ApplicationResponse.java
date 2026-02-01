package com.jobzy.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApplicationResponse {
  private Long id;
  private Long userId;
  private Long jobId;
  private String jobTitle;
  private String company;
  private String status;
  private LocalDateTime appliedAt;
  private String notes;
}
