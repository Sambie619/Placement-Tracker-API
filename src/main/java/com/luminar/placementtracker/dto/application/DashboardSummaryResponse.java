package com.luminar.placementtracker.dto.application;

public record DashboardSummaryResponse(
        long totalCompanies,
        long totalApplications,
        long applied,
        long oa,
        long interview,
        long offer,
        long rejected
) {
}
