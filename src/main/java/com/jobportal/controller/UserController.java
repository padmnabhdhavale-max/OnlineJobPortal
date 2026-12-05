package com.jobportal.controller;

import com.jobportal.entity.User;
import com.jobportal.repository.UserRepository;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Controller
public class UserController {

    private final UserRepository userRepository;

    private final BCryptPasswordEncoder encoder =
            new BCryptPasswordEncoder();

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String register(
            @ModelAttribute User user,
            Model model) {

        String email = user.getEmail() == null ? "" : user.getEmail().trim().toLowerCase();
        String name = user.getName() == null ? "" : user.getName().trim();

        if (name.isEmpty() || email.isEmpty() || user.getPassword() == null || user.getPassword().isEmpty()) {
            model.addAttribute("error", "All fields are required!");
            return "register";
        }

        user.setName(name);
        user.setEmail(email);

        if (userRepository.existsByEmail(email)) {
            model.addAttribute("error",
                    "Email already registered!");
            return "register";
        }

        if (user.getRole() == null ||
                !(user.getRole().equals("EMPLOYER")
                        || user.getRole().equals("JOB_SEEKER"))) {

            model.addAttribute("error",
                    "Please select a valid role!");

            return "register";
        }

        user.setPassword(encoder.encode(user.getPassword()));

        userRepository.save(user);

        return "redirect:/login?registered";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(
            @RequestParam String email,
            @RequestParam String password,
            HttpSession session,
            Model model) {

        String normalizedEmail = email == null ? "" : email.trim().toLowerCase();
        User user = userRepository.findByEmail(normalizedEmail).orElse(null);

        if (user != null &&
                encoder.matches(password, user.getPassword())) {

            session.setAttribute("loggedUser", user);

            return "redirect:/dashboard";
        }

        model.addAttribute("error",
                "Invalid email or password!");

        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate();

        return "redirect:/login";
    }
}
