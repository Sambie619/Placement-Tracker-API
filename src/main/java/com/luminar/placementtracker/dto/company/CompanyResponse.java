package com.luminar.placementtracker.dto.company;

import java.time.LocalDateTime;

public record CompanyResponse(
        Long id,
        String name,
        String website,
        String location,
        String notes,
        LocalDateTime createdAt
) {
}
