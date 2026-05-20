package com.example.jobportal.controller;

import com.example.jobportal.entity.Job;
import com.example.jobportal.service.JobService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class HomeController {

    private final JobService jobService;

    public HomeController(JobService jobService) {
        this.jobService = jobService;
    }

    @GetMapping("/")
    public String home(Model model,
                       @RequestParam(required = false) String location,
                       @RequestParam(required = false) String skills,
                       @RequestParam(required = false) String experience) {
        List<Job> jobs = jobService.searchJobs(location, skills, experience);
        model.addAttribute("jobs", jobs);
        model.addAttribute("location", location);
        model.addAttribute("skills", skills);
        model.addAttribute("experience", experience);
        return "index";
    }

    @GetMapping("/job/{id}")
    public String jobDetail(@PathVariable Long id, Model model) {
        Job job = jobService.findById(id).orElse(null);
        if (job == null) {
            return "redirect:/";
        }
        model.addAttribute("job", job);
        return "job-detail";
    }
}
