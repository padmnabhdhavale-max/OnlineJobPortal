
package com.jobportal.repository;

import com.jobportal.entity.JobApplication;
import com.jobportal.entity.Job;
import com.jobportal.entity.User;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface JobApplicationRepository
        extends JpaRepository<JobApplication, Long> {

    List<JobApplication> findByApplicant(User applicant);

    List<JobApplication> findByJobEmployer(User employer);

    @Query("SELECT a FROM JobApplication a JOIN FETCH a.job j JOIN FETCH a.applicant WHERE j.employer.id = :employerId ORDER BY a.appliedAt DESC")
    List<JobApplication> findApplicationsForEmployer(@Param("employerId") Long employerId);

    @Query("SELECT a FROM JobApplication a JOIN FETCH a.job j WHERE a.applicant.id = :applicantId ORDER BY a.appliedAt DESC")
    List<JobApplication> findApplicationsForApplicant(@Param("applicantId") Long applicantId);

    boolean existsByJobAndApplicant(Job job, User applicant);

    boolean existsByJobIdAndApplicantId(Long jobId, Long applicantId);
}
