package com.libraryms.model.dto.response;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DashboardStatsResponse {
    private long totalBooks;
    private long totalMembers;
    private long activeLoans;
    private long overdueLoans;
}
