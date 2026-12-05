package com.jobportal.controller;

import com.jobportal.entity.User;
import com.jobportal.repository.JobRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    private final JobRepository jobRepository;

    public HomeController(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    @GetMapping("/")
    public String home(
            @RequestParam(required = false) String keyword,
            Model model) {

        model.addAttribute("jobs", jobRepository.findAllOrSearch(keyword));
        model.addAttribute("keyword", keyword == null ? "" : keyword.trim());

        return "home";
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {

        User user = (User) session.getAttribute("loggedUser");

        if (user == null) {
            return "redirect:/login";
        }

        model.addAttribute("user", user);

        return "dashboard";
    }
}
