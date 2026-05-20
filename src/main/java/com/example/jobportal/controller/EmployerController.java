package com.example.jobportal.controller;

import com.example.jobportal.entity.Job;
import com.example.jobportal.security.UserPrincipal;
import com.example.jobportal.service.ApplicationService;
import com.example.jobportal.service.JobService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/employer")
public class EmployerController {

    private final JobService jobService;
    private final ApplicationService applicationService;

    public EmployerController(JobService jobService, ApplicationService applicationService) {
        this.jobService = jobService;
        this.applicationService = applicationService;
    }

    @GetMapping("/post-job")
    public String postJobForm(Model model) {
        model.addAttribute("job", new Job());
        return "post-job";
    }

    @PostMapping("/post-job")
    public String createJob(@ModelAttribute Job job, @AuthenticationPrincipal UserPrincipal currentUser) {
        job.setEmployer(currentUser.getUser());
        jobService.saveJob(job);
        return "redirect:/dashboard";
    }

    @GetMapping("/edit/{id}")
    public String editJob(@PathVariable Long id, Model model, @AuthenticationPrincipal UserPrincipal currentUser) {
        Job job = jobService.findById(id).orElse(null);
        if (job == null || !job.getEmployer().getId().equals(currentUser.getUser().getId())) {
            return "redirect:/dashboard";
        }
        model.addAttribute("job", job);
        return "edit-job";
    }

    @PostMapping("/edit/{id}")
    public String updateJob(@PathVariable Long id, @ModelAttribute Job updatedJob, @AuthenticationPrincipal UserPrincipal currentUser) {
        Job job = jobService.findById(id).orElse(null);
        if (job == null || !job.getEmployer().getId().equals(currentUser.getUser().getId())) {
            return "redirect:/dashboard";
        }
        job.setTitle(updatedJob.getTitle());
        job.setDescription(updatedJob.getDescription());
        job.setSkills(updatedJob.getSkills());
        job.setLocation(updatedJob.getLocation());
        job.setExperience(updatedJob.getExperience());
        job.setSalary(updatedJob.getSalary());
        jobService.saveJob(job);
        return "redirect:/dashboard";
    }

    @PostMapping("/delete/{id}")
    public String deleteJob(@PathVariable Long id, @AuthenticationPrincipal UserPrincipal currentUser) {
        Job job = jobService.findById(id).orElse(null);
        if (job != null && job.getEmployer().getId().equals(currentUser.getUser().getId())) {
            jobService.deleteById(id);
        }
        return "redirect:/dashboard";
    }

    @GetMapping("/job/{id}/applicants")
    public String viewApplicants(@PathVariable Long id, Model model, @AuthenticationPrincipal UserPrincipal currentUser) {
        Job job = jobService.findById(id).orElse(null);
        if (job == null || !job.getEmployer().getId().equals(currentUser.getUser().getId())) {
            return "redirect:/dashboard";
        }
        model.addAttribute("job", job);
        model.addAttribute("applications", applicationService.getApplicationsByJob(id));
        return "applicants";
    }
}
