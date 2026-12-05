
package com.jobportal.repository;

import com.jobportal.entity.JobApplication;
import com.jobportal.entity.Job;
import com.jobportal.entity.User;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface JobApplicationRepository
        extends JpaRepository<JobApplication, Long> {

    List<JobApplication> findByApplicant(User applicant);

    List<JobApplication> findByJobEmployer(User employer);

    boolean existsByJobAndApplicant(Job job, User applicant);
}
