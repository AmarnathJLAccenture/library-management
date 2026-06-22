package com.libraryms.service.impl;

import com.libraryms.model.dto.response.DashboardStatsResponse;
import com.libraryms.model.enums.LoanStatus;
import com.libraryms.repository.BookRepository;
import com.libraryms.repository.LoanRepository;
import com.libraryms.repository.MemberRepository;
import com.libraryms.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final LoanRepository loanRepository;

    @Override
    public DashboardStatsResponse getStats() {
        // TODO: [F-09] Aggregate counts using repositories:
        //
        //   long totalBooks    = bookRepository.count()
        //   long totalMembers  = memberRepository.count()
        //   long activeLoans   = loanRepository.countByStatus(LoanStatus.ACTIVE)
        //   long overdueLoans  = loanRepository.findOverdueLoans(LocalDate.now()).size()
        //
        //   return DashboardStatsResponse.builder()
        //       .totalBooks(totalBooks)
        //       .totalMembers(totalMembers)
        //       .activeLoans(activeLoans)
        //       .overdueLoans(overdueLoans)
        //       .build()
        throw new UnsupportedOperationException("F-09 not implemented yet — see features/loan-management/feature.md");
    }
}
