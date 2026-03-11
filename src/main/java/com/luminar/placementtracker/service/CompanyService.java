package com.luminar.placementtracker.service;

import com.luminar.placementtracker.dto.company.CompanyRequest;
import com.luminar.placementtracker.dto.company.CompanyResponse;
import com.luminar.placementtracker.entity.AppUser;
import com.luminar.placementtracker.entity.Company;
import com.luminar.placementtracker.exception.ResourceNotFoundException;
import com.luminar.placementtracker.repository.CompanyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanyService {

    private final CompanyRepository companyRepository;
    private final CurrentUserService currentUserService;

    public CompanyService(CompanyRepository companyRepository, CurrentUserService currentUserService) {
        this.companyRepository = companyRepository;
        this.currentUserService = currentUserService;
    }

    public CompanyResponse create(CompanyRequest request) {
        AppUser user = currentUserService.getCurrentUser();

        Company company = new Company();
        company.setUser(user);
        applyRequest(company, request);

        Company saved = companyRepository.save(company);
        return toResponse(saved);
    }

    public List<CompanyResponse> listMine() {
        AppUser user = currentUserService.getCurrentUser();
        return companyRepository.findByUserIdOrderByCreatedAtDesc(user.getId())
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public CompanyResponse getMine(Long id) {
        AppUser user = currentUserService.getCurrentUser();
        Company company = companyRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Company not found"));
        return toResponse(company);
    }

    public CompanyResponse updateMine(Long id, CompanyRequest request) {
        AppUser user = currentUserService.getCurrentUser();
        Company company = companyRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Company not found"));

        applyRequest(company, request);
        Company saved = companyRepository.save(company);
        return toResponse(saved);
    }

    public void deleteMine(Long id) {
        AppUser user = currentUserService.getCurrentUser();
        Company company = companyRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Company not found"));
        companyRepository.delete(company);
    }

    private void applyRequest(Company company, CompanyRequest request) {
        company.setName(request.name().trim());
        company.setWebsite(trimToNull(request.website()));
        company.setLocation(trimToNull(request.location()));
        company.setNotes(trimToNull(request.notes()));
    }

    private String trimToNull(String input) {
        if (input == null || input.isBlank()) {
            return null;
        }
        return input.trim();
    }

    private CompanyResponse toResponse(Company company) {
        return new CompanyResponse(
                company.getId(),
                company.getName(),
                company.getWebsite(),
                company.getLocation(),
                company.getNotes(),
                company.getCreatedAt()
        );
    }
}
