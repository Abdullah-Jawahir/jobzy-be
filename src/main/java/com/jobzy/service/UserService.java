package com.jobzy.service;

import com.jobzy.dto.request.UserPreferenceRequest;
import com.jobzy.dto.request.UserSkillsRequest;
import com.jobzy.dto.response.UserPreferenceResponse;
import com.jobzy.model.User;
import com.jobzy.model.UserPreference;
import com.jobzy.model.UserSkill;
import com.jobzy.repository.UserPreferenceRepository;
import com.jobzy.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

  @Autowired
  private UserRepository userRepository;

  @Autowired
  private UserPreferenceRepository userPreferenceRepository;

  @Transactional(readOnly = true)
  public User getUserProfile(String email) {
    return userRepository.findByEmail(email)
        .orElseThrow(() -> new RuntimeException("User not found"));
  }

  @Transactional
  public User updateUserProfile(String email, String firstName, String lastName) {
    User user = userRepository.findByEmail(email)
        .orElseThrow(() -> new RuntimeException("User not found"));

    if (firstName != null)
      user.setFirstName(firstName);
    if (lastName != null)
      user.setLastName(lastName);

    return userRepository.save(user);
  }

  @Transactional
  public UserPreferenceResponse updateUserPreferences(String email, UserPreferenceRequest request) {
    User user = userRepository.findByEmail(email)
        .orElseThrow(() -> new RuntimeException("User not found"));

    UserPreference preferences = userPreferenceRepository.findByUserId(user.getId())
        .orElse(new UserPreference());

    preferences.setUser(user);
    preferences.setPreferredLocations(request.getPreferredLocations());
    preferences.setPreferredJobTypes(request.getPreferredJobTypes());
    preferences.setMinSalary(request.getMinSalary());
    preferences.setMaxSalary(request.getMaxSalary());
    preferences.setRemoteOnly(request.getRemoteOnly());
    preferences.setExperienceLevel(request.getExperienceLevel());

    UserPreference savedPreferences = userPreferenceRepository.save(preferences);

    // Return response with skills included
    UserPreferenceResponse response = new UserPreferenceResponse();
    response.setId(savedPreferences.getId());
    response.setPreferredLocations(savedPreferences.getPreferredLocations());
    response.setPreferredJobTypes(savedPreferences.getPreferredJobTypes());
    response.setMinSalary(savedPreferences.getMinSalary());
    response.setMaxSalary(savedPreferences.getMaxSalary());
    response.setRemoteOnly(savedPreferences.getRemoteOnly());
    response.setExperienceLevel(savedPreferences.getExperienceLevel());
    response.setSkills(user.getSkills());

    return response;
  }

  @Transactional(readOnly = true)
  public UserPreferenceResponse getUserPreferences(String email) {
    User user = userRepository.findByEmail(email)
        .orElseThrow(() -> new RuntimeException("User not found"));

    UserPreference preferences = userPreferenceRepository.findByUserId(user.getId())
        .orElse(new UserPreference());

    UserPreferenceResponse response = new UserPreferenceResponse();
    response.setId(preferences.getId());
    response.setPreferredLocations(preferences.getPreferredLocations());
    response.setPreferredJobTypes(preferences.getPreferredJobTypes());
    response.setMinSalary(preferences.getMinSalary());
    response.setMaxSalary(preferences.getMaxSalary());
    response.setRemoteOnly(preferences.getRemoteOnly());
    response.setExperienceLevel(preferences.getExperienceLevel());
    response.setSkills(user.getSkills());

    return response;
  }

  @Transactional
  public List<UserSkill> updateUserSkills(String email, UserSkillsRequest request) {
    User user = userRepository.findByEmail(email)
        .orElseThrow(() -> new RuntimeException("User not found"));

    // Remove existing skills
    user.getSkills().clear();

    // Add new skills with proficiency levels
    List<UserSkill> newSkills = request.getSkills().stream()
        .map(skillData -> new UserSkill(user, skillData.getSkillName(), skillData.getProficiencyLevel()))
        .collect(Collectors.toList());

    user.getSkills().addAll(newSkills);
    userRepository.save(user);

    return newSkills;
  }
}
