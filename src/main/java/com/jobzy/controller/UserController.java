package com.jobzy.controller;

import com.jobzy.dto.request.UserPreferenceRequest;
import com.jobzy.dto.request.UserSkillsRequest;
import com.jobzy.dto.response.ApiResponse;
import com.jobzy.dto.response.UserPreferenceResponse;
import com.jobzy.model.User;
import com.jobzy.model.UserPreference;
import com.jobzy.model.UserSkill;
import com.jobzy.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*", maxAge = 3600)
public class UserController {

  @Autowired
  private UserService userService;

  @GetMapping("/profile")
  public ResponseEntity<ApiResponse<User>> getUserProfile(Authentication authentication) {
    try {
      String email = authentication.getName();
      User user = userService.getUserProfile(email);
      return ResponseEntity.ok(ApiResponse.success(user));
    } catch (Exception e) {
      return ResponseEntity.notFound().build();
    }
  }

  @PutMapping("/profile")
  public ResponseEntity<ApiResponse<User>> updateUserProfile(
      @RequestBody Map<String, String> updates,
      Authentication authentication) {
    try {
      String email = authentication.getName();
      User user = userService.updateUserProfile(
          email,
          updates.get("firstName"),
          updates.get("lastName"));
      return ResponseEntity.ok(ApiResponse.success("Profile updated successfully", user));
    } catch (Exception e) {
      return ResponseEntity.badRequest()
          .body(ApiResponse.error(e.getMessage()));
    }
  }

  @GetMapping("/preferences")
  public ResponseEntity<ApiResponse<UserPreferenceResponse>> getUserPreferences(Authentication authentication) {
    try {
      String email = authentication.getName();
      UserPreferenceResponse preferences = userService.getUserPreferences(email);
      return ResponseEntity.ok(ApiResponse.success(preferences));
    } catch (Exception e) {
      return ResponseEntity.badRequest()
          .body(ApiResponse.error(e.getMessage()));
    }
  }

  @PutMapping("/preferences")
  public ResponseEntity<ApiResponse<UserPreferenceResponse>> updateUserPreferences(
      @RequestBody UserPreferenceRequest request,
      Authentication authentication) {
    try {
      String email = authentication.getName();
      UserPreferenceResponse preferences = userService.updateUserPreferences(email, request);
      return ResponseEntity.ok(ApiResponse.success("Preferences updated successfully", preferences));
    } catch (Exception e) {
      return ResponseEntity.badRequest()
          .body(ApiResponse.error(e.getMessage()));
    }
  }

  @PutMapping("/skills")
  public ResponseEntity<ApiResponse<List<UserSkill>>> updateUserSkills(
      @RequestBody UserSkillsRequest request,
      Authentication authentication) {
    try {
      String email = authentication.getName();
      List<UserSkill> userSkills = userService.updateUserSkills(email, request);
      return ResponseEntity.ok(ApiResponse.success("Skills updated successfully", userSkills));
    } catch (Exception e) {
      return ResponseEntity.badRequest()
          .body(ApiResponse.error(e.getMessage()));
    }
  }
}
