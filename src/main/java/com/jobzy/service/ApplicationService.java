package com.jobzy.service;

import com.jobzy.dto.request.ApplicationRequest;
import com.jobzy.dto.response.ApplicationResponse;
import com.jobzy.model.Application;
import com.jobzy.model.Job;
import com.jobzy.model.Resume;
import com.jobzy.model.User;
import com.jobzy.repository.ApplicationRepository;
import com.jobzy.repository.JobRepository;
import com.jobzy.repository.ResumeRepository;
import com.jobzy.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ApplicationService {

  @Autowired
  private ApplicationRepository applicationRepository;

  @Autowired
  private UserRepository userRepository;

  @Autowired
  private JobRepository jobRepository;

  @Autowired
  private ResumeRepository resumeRepository;

  @Transactional
  public ApplicationResponse createApplication(ApplicationRequest request, String email) {
    User user = userRepository.findByEmail(email)
        .orElseThrow(() -> new RuntimeException("User not found"));

    Job job = jobRepository.findById(request.getJobId())
        .orElseThrow(() -> new RuntimeException("Job not found"));

    // Check if already applied
    if (applicationRepository.existsByUserIdAndJobId(user.getId(), job.getId())) {
      throw new RuntimeException("Already applied to this job");
    }

    Resume resume = null;
    if (request.getResumeId() != null) {
      resume = resumeRepository.findById(request.getResumeId())
          .orElseThrow(() -> new RuntimeException("Resume not found"));
    }

    Application application = new Application();
    application.setUser(user);
    application.setJob(job);
    application.setResume(resume);
    application.setStatus("SUBMITTED");
    application.setCoverLetter(request.getCoverLetter());
    application.setNotes(request.getNotes());

    Application savedApplication = applicationRepository.save(application);

    return convertToResponse(savedApplication);
  }

  @Transactional(readOnly = true)
  public List<ApplicationResponse> getUserApplications(String email) {
    User user = userRepository.findByEmail(email)
        .orElseThrow(() -> new RuntimeException("User not found"));

    List<Application> applications = applicationRepository.findByUserIdOrderByAppliedAtDesc(user.getId());

    return applications.stream()
        .map(this::convertToResponse)
        .collect(Collectors.toList());
  }

  @Transactional(readOnly = true)
  public ApplicationResponse getApplicationById(Long id, String email) {
    Application application = applicationRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Application not found"));

    User user = userRepository.findByEmail(email)
        .orElseThrow(() -> new RuntimeException("User not found"));

    if (!application.getUser().getId().equals(user.getId())) {
      throw new RuntimeException("Unauthorized access to application");
    }

    return convertToResponse(application);
  }

  @Transactional
  public ApplicationResponse updateApplicationStatus(Long id, String status, String email) {
    Application application = applicationRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Application not found"));

    User user = userRepository.findByEmail(email)
        .orElseThrow(() -> new RuntimeException("User not found"));

    if (!application.getUser().getId().equals(user.getId())) {
      throw new RuntimeException("Unauthorized access to application");
    }

    application.setStatus(status);
    Application updatedApplication = applicationRepository.save(application);

    return convertToResponse(updatedApplication);
  }

  @Transactional
  public void deleteApplication(Long id, String email) {
    Application application = applicationRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Application not found"));

    User user = userRepository.findByEmail(email)
        .orElseThrow(() -> new RuntimeException("User not found"));

    if (!application.getUser().getId().equals(user.getId())) {
      throw new RuntimeException("Unauthorized access to application");
    }

    applicationRepository.delete(application);
  }

  private ApplicationResponse convertToResponse(Application application) {
    ApplicationResponse response = new ApplicationResponse();
    response.setId(application.getId());
    response.setUserId(application.getUser().getId());
    response.setJobId(application.getJob().getId());
    response.setJobTitle(application.getJob().getTitle());
    response.setCompany(application.getJob().getCompany());
    response.setStatus(application.getStatus());
    response.setAppliedAt(application.getAppliedAt());
    response.setNotes(application.getNotes());
    return response;
  }
}
