package com.luminar.placementtracker.service;

import com.luminar.placementtracker.dto.application.ApplicationRequest;
import com.luminar.placementtracker.dto.application.ApplicationResponse;
import com.luminar.placementtracker.dto.application.DashboardSummaryResponse;
import com.luminar.placementtracker.entity.AppUser;
import com.luminar.placementtracker.entity.ApplicationStatus;
import com.luminar.placementtracker.entity.Company;
import com.luminar.placementtracker.entity.JobApplication;
import com.luminar.placementtracker.exception.ResourceNotFoundException;
import com.luminar.placementtracker.repository.CompanyRepository;
import com.luminar.placementtracker.repository.JobApplicationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class JobApplicationService {

    private final JobApplicationRepository jobApplicationRepository;
    private final CompanyRepository companyRepository;
    private final CurrentUserService currentUserService;

    public JobApplicationService(JobApplicationRepository jobApplicationRepository,
                                 CompanyRepository companyRepository,
                                 CurrentUserService currentUserService) {
        this.jobApplicationRepository = jobApplicationRepository;
        this.companyRepository = companyRepository;
        this.currentUserService = currentUserService;
    }

    public ApplicationResponse create(ApplicationRequest request) {
        AppUser user = currentUserService.getCurrentUser();
        Company company = loadCompanyForCurrentUser(request.companyId(), user.getId());

        JobApplication application = new JobApplication();
        application.setUser(user);
        application.setCompany(company);
        applyRequest(application, request, company);

        JobApplication saved = jobApplicationRepository.save(application);
        return jobApplicationRepository.findResponseByIdAndUserId(saved.getId(), user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Application not found"));
    }

    @Transactional(readOnly = true)
    public List<ApplicationResponse> listMine(ApplicationStatus status) {
        AppUser user = currentUserService.getCurrentUser();

        if (status == null) {
            return jobApplicationRepository.findResponsesByUserIdOrderByUpdatedAtDesc(user.getId());
        }

        return jobApplicationRepository.findResponsesByUserIdAndStatusOrderByUpdatedAtDesc(user.getId(), status);
    }

    @Transactional(readOnly = true)
    public ApplicationResponse getMine(Long id) {
        AppUser user = currentUserService.getCurrentUser();
        return jobApplicationRepository.findResponseByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Application not found"));
    }

    public ApplicationResponse updateMine(Long id, ApplicationRequest request) {
        AppUser user = currentUserService.getCurrentUser();
        JobApplication application = jobApplicationRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Application not found"));

        Company company = loadCompanyForCurrentUser(request.companyId(), user.getId());
        application.setCompany(company);

        applyRequest(application, request, company);
        JobApplication saved = jobApplicationRepository.save(application);
        return jobApplicationRepository.findResponseByIdAndUserId(saved.getId(), user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Application not found"));
    }

    public void deleteMine(Long id) {
        AppUser user = currentUserService.getCurrentUser();
        JobApplication application = jobApplicationRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Application not found"));
        jobApplicationRepository.delete(application);
    }

    @Transactional(readOnly = true)
    public DashboardSummaryResponse getSummary() {
        AppUser user = currentUserService.getCurrentUser();
        Long userId = user.getId();

        return new DashboardSummaryResponse(
                companyRepository.countByUserId(userId),
                jobApplicationRepository.countByUserId(userId),
                jobApplicationRepository.countByUserIdAndStatus(userId, ApplicationStatus.APPLIED),
                jobApplicationRepository.countByUserIdAndStatus(userId, ApplicationStatus.OA),
                jobApplicationRepository.countByUserIdAndStatus(userId, ApplicationStatus.INTERVIEW),
                jobApplicationRepository.countByUserIdAndStatus(userId, ApplicationStatus.OFFER),
                jobApplicationRepository.countByUserIdAndStatus(userId, ApplicationStatus.REJECTED)
        );
    }

    private Company loadCompanyForCurrentUser(Long companyId, Long userId) {
        return companyRepository.findByIdAndUserId(companyId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Company not found"));
    }

    private void applyRequest(JobApplication application, ApplicationRequest request, Company company) {
        application.setCompany(company);
        application.setRoleTitle(request.roleTitle().trim());
        application.setSource(trimToNull(request.source()));
        application.setApplicationDate(request.applicationDate());
        application.setStatus(request.status() == null ? ApplicationStatus.APPLIED : request.status());
        application.setFollowUpDate(request.followUpDate());
        application.setNotes(trimToNull(request.notes()));
    }

    private String trimToNull(String input) {
        if (input == null || input.isBlank()) {
            return null;
        }
        return input.trim();
    }
}