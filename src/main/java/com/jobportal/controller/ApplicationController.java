package com.jobportal.controller;

import com.jobportal.entity.Job;
import com.jobportal.entity.User;
import com.jobportal.entity.JobApplication;

import com.jobportal.repository.JobRepository;
import com.jobportal.repository.JobApplicationRepository;
import com.jobportal.repository.UserRepository;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ApplicationController {

    private final JobRepository jobRepository;

    private final JobApplicationRepository applicationRepository;

    private final UserRepository userRepository;

    public ApplicationController(
            JobRepository jobRepository,
            JobApplicationRepository applicationRepository,
            UserRepository userRepository) {

        this.jobRepository = jobRepository;
        this.applicationRepository = applicationRepository;
        this.userRepository = userRepository;
    }

    @PostMapping("/apply/{jobId}")
    public String apply(
            @PathVariable Long jobId,
            HttpSession session) {

        User sessionUser = (User) session.getAttribute("loggedUser");

        if (sessionUser == null) {
            return "redirect:/login";
        }

        if (!"JOB_SEEKER".equals(sessionUser.getRole())) {
            return "redirect:/dashboard";
        }

        User applicant = userRepository.findById(sessionUser.getId()).orElse(null);

        if (applicant == null) {
            session.invalidate();
            return "redirect:/login";
        }

        Job job = jobRepository.findById(jobId).orElse(null);

        if (job == null) {
            return "redirect:/jobs";
        }

        if (applicationRepository.existsByJobIdAndApplicantId(job.getId(), applicant.getId())) {
            return "redirect:/jobs/" + jobId + "?alreadyApplied";
        }

        JobApplication application = new JobApplication();

        application.setJob(job);
        application.setApplicant(applicant);
        application.setStatus("Pending");

        applicationRepository.save(application);

        return "redirect:/my-applications";
    }

    @GetMapping("/my-applications")
    public String myApplications(
            HttpSession session,
            Model model) {

        User sessionUser = (User) session.getAttribute("loggedUser");

        if (sessionUser == null) {
            return "redirect:/login";
        }

        if (!"JOB_SEEKER".equals(sessionUser.getRole())) {
            return "redirect:/dashboard";
        }

        model.addAttribute(
                "applications",
                applicationRepository.findApplicationsForApplicant(sessionUser.getId())
        );

        return "my-applications";
    }

    @GetMapping({"/received-applications", "/applicants"})
    public String receivedApplications(
            HttpSession session,
            Model model) {

        User sessionUser = (User) session.getAttribute("loggedUser");

        if (sessionUser == null) {
            return "redirect:/login";
        }

        if (!"EMPLOYER".equals(sessionUser.getRole())) {
            return "redirect:/dashboard";
        }

        model.addAttribute(
                "applications",
                applicationRepository.findApplicationsForEmployer(sessionUser.getId())
        );

        return "applicants";
    }

    @PostMapping("/application/update/{id}")
    public String updateStatus(
            @PathVariable Long id,
            @RequestParam String status,
            HttpSession session) {

        User sessionUser = (User) session.getAttribute("loggedUser");

        if (sessionUser == null) {
            return "redirect:/login";
        }

        if (!"EMPLOYER".equals(sessionUser.getRole())) {
            return "redirect:/dashboard";
        }

        if (!"Pending".equals(status)
                && !"Accepted".equals(status)
                && !"Rejected".equals(status)) {
            return "redirect:/received-applications";
        }

        JobApplication application =
                applicationRepository.findById(id).orElse(null);

        if (application != null &&
                application.getJob() != null &&
                application.getJob().getEmployer() != null &&
                application.getJob().getEmployer().getId()
                        .equals(sessionUser.getId())) {

            application.setStatus(status);

            applicationRepository.save(application);
        }

        return "redirect:/received-applications";
    }
}
