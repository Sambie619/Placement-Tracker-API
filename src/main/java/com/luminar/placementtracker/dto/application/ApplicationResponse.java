package com.luminar.placementtracker.dto.application;

import com.luminar.placementtracker.entity.ApplicationStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record ApplicationResponse(
        Long id,
        Long companyId,
        String companyName,
        String roleTitle,
        String source,
        LocalDate applicationDate,
        ApplicationStatus status,
        LocalDate followUpDate,
        String notes,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
