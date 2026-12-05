package com.jobportal.controller;

import com.jobportal.entity.Job;
import com.jobportal.entity.User;
import com.jobportal.repository.JobRepository;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class JobController {

    private final JobRepository jobRepository;

    public JobController(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    @GetMapping("/jobs")
    public String jobs(
            @RequestParam(required = false) String keyword,
            Model model) {

        model.addAttribute("jobs", jobRepository.findAllOrSearch(keyword));
        model.addAttribute("keyword", keyword == null ? "" : keyword.trim());

        return "jobs";
    }

    @GetMapping("/jobs/new")
    public String jobForm(HttpSession session) {

        User user = (User) session.getAttribute("loggedUser");

        if (user == null) {
            return "redirect:/login";
        }

        if (!"EMPLOYER".equals(user.getRole())) {
            return "redirect:/dashboard";
        }

        return "post-job";
    }

    @PostMapping("/jobs/save")
    public String saveJob(
            @ModelAttribute Job job,
            HttpSession session) {

        User user = (User) session.getAttribute("loggedUser");

        if (user == null) {
            return "redirect:/login";
        }

        if (!"EMPLOYER".equals(user.getRole())) {
            return "redirect:/dashboard";
        }

        job.setEmployer(user);

        jobRepository.save(job);

        return "redirect:/jobs";
    }

    @GetMapping("/jobs/{id}")
    public String jobDetails(
            @PathVariable Long id,
            Model model) {

        Job job = jobRepository.findById(id).orElse(null);

        if (job == null) {
            return "redirect:/jobs";
        }

        model.addAttribute("job", job);

        return "job-detail";
    }

    @GetMapping("/my-jobs")
    public String myJobs(
            HttpSession session,
            Model model) {

        User user = (User) session.getAttribute("loggedUser");

        if (user == null ||
                !"EMPLOYER".equals(user.getRole())) {
            return "redirect:/login";
        }

        model.addAttribute(
                "jobs",
                jobRepository.findByEmployer(user)
        );

        return "my-jobs";
    }
}
