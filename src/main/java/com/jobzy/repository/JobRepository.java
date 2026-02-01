package com.jobzy.repository;

import com.jobzy.model.Job;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobRepository extends JpaRepository<Job, Long>, JpaSpecificationExecutor<Job> {
  Page<Job> findByIsActiveTrue(Pageable pageable);

  @Query("SELECT j FROM Job j WHERE j.isActive = true AND " +
      "(LOWER(j.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
      "LOWER(j.company) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
      "LOWER(j.description) LIKE LOWER(CONCAT('%', :keyword, '%')))")
  Page<Job> searchJobs(@Param("keyword") String keyword, Pageable pageable);

  List<Job> findTop10ByIsActiveTrueOrderByPostedAtDesc();
}
