package com.example.jobportal.controller;

import com.example.jobportal.entity.Application;
import com.example.jobportal.security.UserPrincipal;
import com.example.jobportal.service.ApplicationService;
import com.example.jobportal.service.JobService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping
public class ApplicationController {

    private final JobService jobService;
    private final ApplicationService applicationService;

    public ApplicationController(JobService jobService, ApplicationService applicationService) {
        this.jobService = jobService;
        this.applicationService = applicationService;
    }

    @PostMapping("/jobs/{jobId}/apply")
    public String applyForJob(@PathVariable Long jobId, @AuthenticationPrincipal UserPrincipal currentUser) {
        var job = jobService.findById(jobId).orElse(null);
        if (job == null) {
            return "redirect:/?error";
        }
        applicationService.applyToJob(currentUser.getUser(), job);
        return "redirect:/dashboard";
    }

    @GetMapping("/applications")
    public String viewApplicationStatus(@AuthenticationPrincipal UserPrincipal currentUser, Model model) {
        model.addAttribute("applications", applicationService.getApplicationsByApplicant(currentUser.getUser().getId()));
        return "applications";
    }

    @PostMapping("/employer/application/{id}/status")
    public String updateApplicationStatus(@PathVariable Long id, String status, @AuthenticationPrincipal UserPrincipal currentUser) {
        Application application = applicationService.findById(id).orElse(null);
        if (application == null) {
            return "redirect:/dashboard";
        }
        if (!application.getJob().getEmployer().getId().equals(currentUser.getUser().getId())) {
            return "redirect:/dashboard";
        }
        applicationService.updateStatus(application, status);
        return "redirect:/employer/job/" + application.getJob().getId() + "/applicants";
    }
}
