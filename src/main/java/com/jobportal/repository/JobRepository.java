package com.jobportal.repository;

import com.jobportal.entity.Job;
import com.jobportal.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long> {

    List<Job> findAllByOrderByPostedAtDesc();

    List<Job> findByEmployer(User employer);

    List<Job> findByEmployerIdOrderByPostedAtDesc(Long employerId);

    List<Job> findByEmployerEmail(String email);

    boolean existsByTitleIgnoreCaseAndCompanyIgnoreCase(String title, String company);

    @Query("SELECT j FROM Job j WHERE " +
           "LOWER(j.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(j.company) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(j.location) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "ORDER BY j.postedAt DESC")
    List<Job> searchJobs(@Param("keyword") String keyword);

    default List<Job> findAllOrSearch(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return findAllByOrderByPostedAtDesc();
        }
        return searchJobs(keyword.trim());
    }
}
