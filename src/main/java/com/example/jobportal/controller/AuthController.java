package com.example.jobportal.controller;

import com.example.jobportal.entity.User;
import com.example.jobportal.security.UserPrincipal;
import com.example.jobportal.service.ApplicationService;
import com.example.jobportal.service.JobService;
import com.example.jobportal.service.UserService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Controller
@RequestMapping
public class AuthController {

    private final UserService userService;
    private final JobService jobService;
    private final ApplicationService applicationService;
    private final Path uploadDir;

    public AuthController(UserService userService,
                          JobService jobService,
                          ApplicationService applicationService,
                          @Value("${app.upload.dir}") String uploadDir) {
        this.userService = userService;
        this.jobService = jobService;
        this.applicationService = applicationService;
        this.uploadDir = Paths.get(uploadDir);
        try {
            Files.createDirectories(this.uploadDir);
        } catch (IOException ex) {
            throw new RuntimeException("Unable to create upload directory.", ex);
        }
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute User user, Model model) {
        if (userService.existsByUsername(user.getUsername())) {
            model.addAttribute("error", "Username already exists.");
            return "register";
        }
        if (userService.existsByEmail(user.getEmail())) {
            model.addAttribute("error", "Email already exists.");
            return "register";
        }
        if (user.getRole() == null || user.getRole().isBlank()) {
            user.setRole("STUDENT");
        }
        userService.saveUser(user);
        return "redirect:/login?registered";
    }

    @GetMapping("/dashboard")
    public String dashboard(@AuthenticationPrincipal UserPrincipal currentUser, Model model) {
        if (currentUser == null) {
            return "redirect:/login";
        }
        User user = currentUser.getUser();
        model.addAttribute("user", user);
        if (user.getRole().equals("EMPLOYER")) {
            model.addAttribute("jobs", jobService.findByEmployerId(user.getId()));
            return "employer-dashboard";
        }
        model.addAttribute("applications", applicationService.getApplicationsByApplicant(user.getId()));
        model.addAttribute("jobs", jobService.findAllJobs());
        return "dashboard";
    }

    @GetMapping("/profile")
    public String profile(@AuthenticationPrincipal UserPrincipal currentUser, Model model) {
        User user = currentUser.getUser();
        model.addAttribute("user", user);
        return "profile";
    }

    @PostMapping("/profile")
    public String updateProfile(@AuthenticationPrincipal UserPrincipal currentUser,
                                @ModelAttribute User profile,
                                MultipartFile resume,
                                Model model) {
        User user = currentUser.getUser();
        user.setFullName(profile.getFullName());
        user.setLocation(profile.getLocation());
        if (resume != null && !resume.isEmpty()) {
            String originalFilename = resume.getOriginalFilename();
            if (originalFilename != null) {
                String filename = StringUtils.cleanPath(originalFilename);
                try {
                    Path target = uploadDir.resolve(filename);
                    if (target != null) {
                        resume.transferTo(target);
                        user.setResumePath(target.toString());
                    }
                } catch (IOException ex) {
                    model.addAttribute("error", "Could not upload file.");
                    return "profile";
                }
            } else {
                model.addAttribute("error", "Invalid file name.");
                return "profile";
            }
        }
        userService.updateProfile(user);
        model.addAttribute("success", "Profile updated successfully.");
        model.addAttribute("user", user);
        return "profile";
    }
}
