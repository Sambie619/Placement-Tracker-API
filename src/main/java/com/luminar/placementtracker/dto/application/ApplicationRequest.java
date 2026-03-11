package com.luminar.placementtracker.dto.application;

import com.luminar.placementtracker.entity.ApplicationStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record ApplicationRequest(
        @NotNull(message = "companyId is required")
        Long companyId,

        @NotBlank(message = "roleTitle is required")
        @Size(min = 2, max = 120, message = "roleTitle must be between 2 and 120 chars")
        String roleTitle,

        String source,

        @NotNull(message = "applicationDate is required")
        LocalDate applicationDate,

        ApplicationStatus status,

        LocalDate followUpDate,

        @Size(max = 1000, message = "Notes can be at most 1000 chars")
        String notes
) {
}
