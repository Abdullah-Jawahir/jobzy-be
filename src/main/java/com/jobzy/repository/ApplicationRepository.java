package com.jobzy.repository;

import com.jobzy.model.Application;
import com.jobzy.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {
  List<Application> findByUserOrderByAppliedAtDesc(User user);

  List<Application> findByUserIdOrderByAppliedAtDesc(Long userId);

  Optional<Application> findByUserIdAndJobId(Long userId, Long jobId);

  Boolean existsByUserIdAndJobId(Long userId, Long jobId);
}
