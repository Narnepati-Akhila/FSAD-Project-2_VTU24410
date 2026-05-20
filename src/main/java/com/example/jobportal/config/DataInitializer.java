package com.example.jobportal.config;

import com.example.jobportal.entity.Job;
import com.example.jobportal.entity.User;
import com.example.jobportal.service.JobService;
import com.example.jobportal.service.UserService;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer {

    private final UserService userService;
    private final JobService jobService;

    public DataInitializer(UserService userService, JobService jobService) {
        this.userService = userService;
        this.jobService = jobService;
    }

    @PostConstruct
    public void initData() {
        if (userService.existsByUsername("employer1")) {
            return;
        }

        User employer = new User();
        employer.setFullName("Acme HR");
        employer.setUsername("employer1");
        employer.setEmail("employer1@example.com");
        employer.setPassword("password");
        employer.setRole("EMPLOYER");
        userService.saveUser(employer);

        User student = new User();
        student.setFullName("Campus Student");
        student.setUsername("student1");
        student.setEmail("student1@example.com");
        student.setPassword("password");
        student.setRole("STUDENT");
        userService.saveUser(student);

        Job job1 = new Job();
        job1.setTitle("Junior Java Developer");
        job1.setDescription("Build Spring Boot applications and collaborate with engineers.");
        job1.setSkills("Java, Spring Boot, SQL");
        job1.setLocation("Remote");
        job1.setExperience("0-2 years");
        job1.setSalary("$40,000 - $55,000");
        job1.setEmployer(employer);
        jobService.saveJob(job1);

        Job job2 = new Job();
        job2.setTitle("Frontend Intern");
        job2.setDescription("Assist in the creation of responsive UIs using HTML, CSS and JavaScript.");
        job2.setSkills("HTML, CSS, JavaScript");
        job2.setLocation("Onsite");
        job2.setExperience("0-1 years");
        job2.setSalary("$15/hr");
        job2.setEmployer(employer);
        jobService.saveJob(job2);
    }
}
