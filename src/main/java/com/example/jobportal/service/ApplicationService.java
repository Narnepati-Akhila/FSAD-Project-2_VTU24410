package com.example.jobportal.service;

import com.example.jobportal.entity.Application;
import com.example.jobportal.entity.Job;
import com.example.jobportal.entity.User;
import com.example.jobportal.repository.ApplicationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final MailService mailService;

    public ApplicationService(ApplicationRepository applicationRepository, MailService mailService) {
        this.applicationRepository = applicationRepository;
        this.mailService = mailService;
    }

    public Application applyToJob(User applicant, Job job) {
        Application application = new Application();
        application.setApplicant(applicant);
        application.setJob(job);
        application.setStatus("Applied");
        Application savedApplication = applicationRepository.save(application);
        notifyApplicationCreated(savedApplication);
        return savedApplication;
    }

    public List<Application> getApplicationsByApplicant(Long applicantId) {
        return applicationRepository.findByApplicantId(applicantId);
    }

    public List<Application> getApplicationsByJob(Long jobId) {
        return applicationRepository.findByJobId(jobId);
    }

    public Optional<Application> findById(Long id) {
        if (id == null) {
            return Optional.empty();
        }
        return applicationRepository.findById(id);
    }

    public Application updateStatus(Application application, String status) {
        if (application == null) {
            throw new IllegalArgumentException("Application cannot be null");
        }
        String oldStatus = application.getStatus();
        application.setStatus(status);
        Application saved = applicationRepository.save(application);
        if (!Objects.equals(oldStatus, status)) {
            notifyStatusUpdated(saved);
        }
        return saved;
    }

    public Application save(Application application) {
        if (application == null) {
            throw new IllegalArgumentException("Application cannot be null");
        }
        return applicationRepository.save(application);
    }

    private void notifyApplicationCreated(Application application) {
        if (application == null || application.getApplicant() == null || application.getJob() == null) {
            return;
        }

        String applicantSubject = "Application submitted for " + application.getJob().getTitle();
        String applicantBody = "Hi " + application.getApplicant().getFullName() + ",\n\n"
                + "Your application for the job '" + application.getJob().getTitle() + "' has been submitted successfully.\n"
                + "Current status: " + application.getStatus() + "\n\n"
                + "You can view your application status on the portal.\n\n"
                + "Best of luck,\nJob Portal Team";
        mailService.sendSimpleMessage(application.getApplicant().getEmail(), applicantSubject, applicantBody);

        if (application.getJob().getEmployer() != null) {
            String employerSubject = "New applicant for " + application.getJob().getTitle();
            String employerBody = "Hi " + application.getJob().getEmployer().getFullName() + ",\n\n"
                    + application.getApplicant().getFullName() + " has applied for your job posting '"
                    + application.getJob().getTitle() + "'.\n\n"
                    + "Check the applicant list in your dashboard.\n\n"
                    + "Best,\nJob Portal Team";
            mailService.sendSimpleMessage(application.getJob().getEmployer().getEmail(), employerSubject, employerBody);
        }
    }

    private void notifyStatusUpdated(Application application) {
        if (application == null || application.getApplicant() == null || application.getJob() == null) {
            return;
        }

        String applicantSubject = "Application status updated for " + application.getJob().getTitle();
        String applicantBody = "Hi " + application.getApplicant().getFullName() + ",\n\n"
                + "The status of your application for '" + application.getJob().getTitle() + "' has been updated to: "
                + application.getStatus() + ".\n\n"
                + "Visit the portal to see more details.\n\n"
                + "Best,\nJob Portal Team";
        mailService.sendSimpleMessage(application.getApplicant().getEmail(), applicantSubject, applicantBody);
    }
}
