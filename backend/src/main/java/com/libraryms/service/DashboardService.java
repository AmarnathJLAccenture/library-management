package com.libraryms.service;

import com.libraryms.model.dto.response.DashboardStatsResponse;

public interface DashboardService {

    /** F-09: Aggregate counts for the dashboard summary cards */
    DashboardStatsResponse getStats();
}
