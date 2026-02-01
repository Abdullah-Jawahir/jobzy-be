package com.jobzy.controller;

import com.jobzy.dto.request.ApplicationRequest;
import com.jobzy.dto.response.ApiResponse;
import com.jobzy.dto.response.ApplicationResponse;
import com.jobzy.service.ApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
@CrossOrigin(origins = "*", maxAge = 3600)
public class ApplicationController {

  @Autowired
  private ApplicationService applicationService;

  @PostMapping
  public ResponseEntity<ApiResponse<ApplicationResponse>> createApplication(
      @RequestBody ApplicationRequest request,
      Authentication authentication) {
    try {
      String email = authentication.getName();
      ApplicationResponse response = applicationService.createApplication(request, email);
      return ResponseEntity.status(HttpStatus.CREATED)
          .body(ApiResponse.success("Application submitted successfully", response));
    } catch (Exception e) {
      return ResponseEntity.badRequest()
          .body(ApiResponse.error(e.getMessage()));
    }
  }

  @GetMapping
  public ResponseEntity<ApiResponse<List<ApplicationResponse>>> getUserApplications(
      Authentication authentication) {
    try {
      String email = authentication.getName();
      List<ApplicationResponse> applications = applicationService.getUserApplications(email);
      return ResponseEntity.ok(ApiResponse.success(applications));
    } catch (Exception e) {
      return ResponseEntity.badRequest()
          .body(ApiResponse.error(e.getMessage()));
    }
  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<ApplicationResponse>> getApplicationById(
      @PathVariable Long id,
      Authentication authentication) {
    try {
      String email = authentication.getName();
      ApplicationResponse response = applicationService.getApplicationById(id, email);
      return ResponseEntity.ok(ApiResponse.success(response));
    } catch (Exception e) {
      return ResponseEntity.notFound().build();
    }
  }

  @PatchMapping("/{id}/status")
  public ResponseEntity<ApiResponse<ApplicationResponse>> updateApplicationStatus(
      @PathVariable Long id,
      @RequestParam String status,
      Authentication authentication) {
    try {
      String email = authentication.getName();
      ApplicationResponse response = applicationService.updateApplicationStatus(id, status, email);
      return ResponseEntity.ok(ApiResponse.success("Status updated successfully", response));
    } catch (Exception e) {
      return ResponseEntity.badRequest()
          .body(ApiResponse.error(e.getMessage()));
    }
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Void>> deleteApplication(
      @PathVariable Long id,
      Authentication authentication) {
    try {
      String email = authentication.getName();
      applicationService.deleteApplication(id, email);
      return ResponseEntity.ok(ApiResponse.success("Application deleted successfully", null));
    } catch (Exception e) {
      return ResponseEntity.badRequest()
          .body(ApiResponse.error(e.getMessage()));
    }
  }
}
