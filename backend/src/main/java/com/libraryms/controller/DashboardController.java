package com.libraryms.controller;

import com.libraryms.model.dto.response.DashboardStatsResponse;
import com.libraryms.service.DashboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
@Tag(name = "Dashboard", description = "Summary statistics for the library dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/stats")
    @Operation(summary = "Get dashboard stats", description = "Returns total counts of books, members, active loans, and overdue loans.")
    @ApiResponse(responseCode = "200", description = "Stats retrieved")
    public ResponseEntity<DashboardStatsResponse> getStats() {
        // TODO: [F-09] return ResponseEntity.ok(dashboardService.getStats());
        return ResponseEntity.ok(DashboardStatsResponse.builder()
                .totalBooks(0).totalMembers(0).activeLoans(0).overdueLoans(0)
                .build());
    }
}
