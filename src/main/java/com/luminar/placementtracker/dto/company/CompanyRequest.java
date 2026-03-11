package com.luminar.placementtracker.dto.company;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CompanyRequest(
        @NotBlank(message = "Company name is required")
        String name,

        String website,

        String location,

        @Size(max = 1000, message = "Notes can be at most 1000 chars")
        String notes
) {
}
