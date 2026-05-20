package com.example.jobportal.service;

import com.example.jobportal.entity.Job;
import com.example.jobportal.repository.JobRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JobService {

    private final JobRepository jobRepository;

    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    public List<Job> findAllJobs() {
        return jobRepository.findAll();
    }

    public Optional<Job> findById(Long id) {
        if (id == null) {
            return Optional.empty();
        }
        return jobRepository.findById(id);
    }

    public Job saveJob(Job job) {
        if (job == null) {
            throw new IllegalArgumentException("Job cannot be null");
        }
        return jobRepository.save(job);
    }

    public void deleteById(Long id) {
        if (id != null) {
            jobRepository.deleteById(id);
        }
    }

    public List<Job> searchJobs(String location, String skills, String experience) {
        if (location != null && !location.isBlank()) {
            return jobRepository.findByLocationContainingIgnoreCase(location);
        }
        if (skills != null && !skills.isBlank()) {
            return jobRepository.findBySkillsContainingIgnoreCase(skills);
        }
        if (experience != null && !experience.isBlank()) {
            return jobRepository.findByExperienceContainingIgnoreCase(experience);
        }
        return jobRepository.findAll();
    }

    public List<Job> findByEmployerId(Long employerId) {
        return jobRepository.findByEmployerId(employerId);
    }
}
