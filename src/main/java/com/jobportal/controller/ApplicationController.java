package com.jobportal.controller;

import com.jobportal.entity.Job;
import com.jobportal.entity.User;
import com.jobportal.entity.JobApplication;

import com.jobportal.repository.JobRepository;
import com.jobportal.repository.JobApplicationRepository;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ApplicationController {

    private final JobRepository jobRepository;

    private final JobApplicationRepository applicationRepository;

    public ApplicationController(
            JobRepository jobRepository,
            JobApplicationRepository applicationRepository) {

        this.jobRepository = jobRepository;
        this.applicationRepository = applicationRepository;
    }

    @PostMapping("/apply/{jobId}")
    public String apply(
            @PathVariable Long jobId,
            HttpSession session) {

        User user = (User) session.getAttribute("loggedUser");

        if (user == null) {
            return "redirect:/login";
        }

        if (!"JOB_SEEKER".equals(user.getRole())) {
            return "redirect:/dashboard";
        }

        Job job = jobRepository.findById(jobId).orElse(null);

        if (job == null) {
            return "redirect:/jobs";
        }

        if (applicationRepository.existsByJobAndApplicant(job, user)) {
            return "redirect:/jobs/" + jobId + "?alreadyApplied";
        }

        JobApplication application = new JobApplication();

        application.setJob(job);
        application.setApplicant(user);
        application.setStatus("Pending");

        applicationRepository.save(application);

        return "redirect:/my-applications";
    }

    @GetMapping("/my-applications")
    public String myApplications(
            HttpSession session,
            Model model) {

        User user = (User) session.getAttribute("loggedUser");

        if (user == null) {
            return "redirect:/login";
        }

        if (!"JOB_SEEKER".equals(user.getRole())) {
            return "redirect:/dashboard";
        }

        model.addAttribute(
                "applications",
                applicationRepository.findByApplicant(user)
        );

        return "my-applications";
    }

    @GetMapping({"/received-applications", "/applicants"})
    public String receivedApplications(
            HttpSession session,
            Model model) {

        User user = (User) session.getAttribute("loggedUser");

        if (user == null ||
                !"EMPLOYER".equals(user.getRole())) {
            return "redirect:/login";
        }

        model.addAttribute(
                "applications",
                applicationRepository.findByJobEmployer(user)
        );

        return "applicants";
    }

    @PostMapping("/application/update/{id}")
    public String updateStatus(
            @PathVariable Long id,
            @RequestParam String status,
            HttpSession session) {

        User user = (User) session.getAttribute("loggedUser");

        if (user == null ||
                !"EMPLOYER".equals(user.getRole())) {
            return "redirect:/login";
        }

        if (!status.equals("Pending")
                && !status.equals("Accepted")
                && !status.equals("Rejected")) {
            return "redirect:/received-applications";
        }

        JobApplication application =
                applicationRepository.findById(id).orElse(null);

        if (application != null &&
                application.getJob() != null &&
                application.getJob().getEmployer() != null &&
                application.getJob().getEmployer().getId()
                        .equals(user.getId())) {

            application.setStatus(status);

            applicationRepository.save(application);
        }

        return "redirect:/received-applications";
    }
}
