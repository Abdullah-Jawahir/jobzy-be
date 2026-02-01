package com.jobzy.controller;

import com.jobzy.dto.response.ApiResponse;
import com.jobzy.dto.response.JobResponse;
import com.jobzy.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@CrossOrigin(origins = "*", maxAge = 3600)
public class JobController {

  @Autowired
  private JobService jobService;

  @GetMapping
  public ResponseEntity<ApiResponse<Page<JobResponse>>> getAllJobs(
      @RequestParam(required = false) String location,
      @RequestParam(required = false) String type,
      @RequestParam(defaultValue = "0") Integer page,
      @RequestParam(defaultValue = "20") Integer size,
      @RequestParam(defaultValue = "recent") String sort,
      Authentication authentication) {
    try {
      String email = authentication != null ? authentication.getName() : null;
      Page<JobResponse> jobs = jobService.getAllJobs(location, type, page, size, sort, email);
      return ResponseEntity.ok(ApiResponse.success(jobs));
    } catch (Exception e) {
      return ResponseEntity.badRequest()
          .body(ApiResponse.error("Error fetching jobs: " + e.getMessage()));
    }
  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<JobResponse>> getJobById(
      @PathVariable Long id,
      Authentication authentication) {
    try {
      String email = authentication != null ? authentication.getName() : null;
      JobResponse job = jobService.getJobById(id, email);
      return ResponseEntity.ok(ApiResponse.success(job));
    } catch (Exception e) {
      return ResponseEntity.notFound().build();
    }
  }

  @GetMapping("/search")
  public ResponseEntity<ApiResponse<Page<JobResponse>>> searchJobs(
      @RequestParam String keyword,
      @RequestParam(defaultValue = "0") Integer page,
      @RequestParam(defaultValue = "20") Integer size,
      Authentication authentication) {
    try {
      String email = authentication != null ? authentication.getName() : null;
      Page<JobResponse> jobs = jobService.searchJobs(keyword, page, size, email);
      return ResponseEntity.ok(ApiResponse.success(jobs));
    } catch (Exception e) {
      return ResponseEntity.badRequest()
          .body(ApiResponse.error("Error searching jobs: " + e.getMessage()));
    }
  }

  @GetMapping("/matches")
  public ResponseEntity<ApiResponse<List<JobResponse>>> getMatchedJobs(Authentication authentication) {
    try {
      String email = authentication.getName();
      List<JobResponse> jobs = jobService.getMatchedJobs(email);
      return ResponseEntity.ok(ApiResponse.success(jobs));
    } catch (Exception e) {
      return ResponseEntity.badRequest()
          .body(ApiResponse.error("Error fetching matched jobs: " + e.getMessage()));
    }
  }
}
