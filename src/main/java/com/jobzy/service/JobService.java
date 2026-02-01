package com.jobzy.service;

import com.jobzy.dto.response.JobResponse;
import com.jobzy.model.Job;
import com.jobzy.model.JobSkill;
import com.jobzy.model.User;
import com.jobzy.model.UserSkill;
import com.jobzy.repository.JobRepository;
import com.jobzy.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class JobService {

  @Autowired
  private JobRepository jobRepository;

  @Autowired
  private UserRepository userRepository;

  @Transactional(readOnly = true)
  public Page<JobResponse> getAllJobs(String location, String type, Integer page, Integer size, String sort,
      String email) {
    Pageable pageable = createPageable(page, size, sort);

    Specification<Job> spec = Specification.where(null);
    spec = spec.and((root, query, cb) -> cb.equal(root.get("isActive"), true));

    if (location != null && !location.isEmpty()) {
      spec = spec.and((root, query, cb) -> cb.like(cb.lower(root.get("location")), "%" + location.toLowerCase() + "%"));
    }

    if (type != null && !type.isEmpty()) {
      spec = spec.and((root, query, cb) -> cb.equal(cb.lower(root.get("type")), type.toLowerCase()));
    }

    Page<Job> jobs = jobRepository.findAll(spec, pageable);

    User user = null;
    if (email != null) {
      user = userRepository.findByEmail(email).orElse(null);
    }

    final User finalUser = user;
    return jobs.map(job -> convertToResponse(job, finalUser));
  }

  @Transactional(readOnly = true)
  public JobResponse getJobById(Long id, String email) {
    Job job = jobRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Job not found with id: " + id));

    User user = null;
    if (email != null) {
      user = userRepository.findByEmail(email).orElse(null);
    }

    return convertToResponse(job, user);
  }

  @Transactional(readOnly = true)
  public Page<JobResponse> searchJobs(String keyword, Integer page, Integer size, String email) {
    Pageable pageable = createPageable(page, size, "recent");
    Page<Job> jobs = jobRepository.searchJobs(keyword, pageable);

    User user = null;
    if (email != null) {
      user = userRepository.findByEmail(email).orElse(null);
    }

    final User finalUser = user;
    return jobs.map(job -> convertToResponse(job, finalUser));
  }

  @Transactional(readOnly = true)
  public List<JobResponse> getMatchedJobs(String email) {
    User user = userRepository.findByEmail(email)
        .orElseThrow(() -> new RuntimeException("User not found"));

    List<Job> allJobs = jobRepository.findTop10ByIsActiveTrueOrderByPostedAtDesc();

    return allJobs.stream()
        .map(job -> convertToResponse(job, user))
        .filter(jobResponse -> jobResponse.getFitScore() != null && jobResponse.getFitScore() >= 60)
        .sorted((j1, j2) -> j2.getFitScore().compareTo(j1.getFitScore()))
        .collect(Collectors.toList());
  }

  private JobResponse convertToResponse(Job job, User user) {
    JobResponse response = new JobResponse();
    response.setId(job.getId());
    response.setTitle(job.getTitle());
    response.setCompany(job.getCompany());
    response.setLocation(job.getLocation());
    response.setType(job.getType());
    response.setSalary(job.getSalary());
    response.setDescription(job.getDescription());
    response.setRequirements(job.getRequirements());
    response.setPostedAt(job.getPostedAt());
    response.setExperienceLevel(job.getExperienceLevel());

    List<String> skills = job.getSkills().stream()
        .map(JobSkill::getSkillName)
        .collect(Collectors.toList());
    response.setSkills(skills);

    // Calculate fit score if user is provided
    if (user != null) {
      response.setFitScore(calculateFitScore(job, user));
    }

    return response;
  }

  private Integer calculateFitScore(Job job, User user) {
    if (user.getSkills() == null || user.getSkills().isEmpty()) {
      return 50; // Default score if no user skills
    }

    Set<String> userSkills = user.getSkills().stream()
        .map(skill -> skill.getSkillName().toLowerCase())
        .collect(Collectors.toSet());

    Set<String> jobSkills = job.getSkills().stream()
        .map(skill -> skill.getSkillName().toLowerCase())
        .collect(Collectors.toSet());

    if (jobSkills.isEmpty()) {
      return 50;
    }

    // Calculate skill match percentage
    Set<String> matchedSkills = new HashSet<>(userSkills);
    matchedSkills.retainAll(jobSkills);

    double skillMatchPercentage = (double) matchedSkills.size() / jobSkills.size();
    int score = (int) (skillMatchPercentage * 100);

    // Ensure score is between 0 and 100
    return Math.min(100, Math.max(0, score));
  }

  private Pageable createPageable(Integer page, Integer size, String sort) {
    int pageNumber = (page != null && page >= 0) ? page : 0;
    int pageSize = (size != null && size > 0) ? size : 20;

    Sort sorting = Sort.by(Sort.Direction.DESC, "postedAt");
    if ("recent".equals(sort)) {
      sorting = Sort.by(Sort.Direction.DESC, "postedAt");
    } else if ("salary".equals(sort)) {
      sorting = Sort.by(Sort.Direction.DESC, "salary");
    }

    return PageRequest.of(pageNumber, pageSize, sorting);
  }
}
