package com.jobzy.dto.request;

import lombok.Data;

@Data
public class ApplicationRequest {
  private Long jobId;
  private Long resumeId;
  private String coverLetter;
  private String notes;
}
