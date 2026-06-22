package com.libraryms.service.impl;

import com.libraryms.exception.BusinessRuleException;
import com.libraryms.exception.ResourceNotFoundException;
import com.libraryms.model.dto.request.LoanRequest;
import com.libraryms.model.dto.response.LoanResponse;
import com.libraryms.model.entity.Book;
import com.libraryms.model.entity.Loan;
import com.libraryms.model.entity.Member;
import com.libraryms.model.enums.LoanStatus;
import com.libraryms.model.enums.MemberStatus;
import com.libraryms.repository.BookRepository;
import com.libraryms.repository.LoanRepository;
import com.libraryms.repository.MemberRepository;
import com.libraryms.service.LoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LoanServiceImpl implements LoanService {

    private final LoanRepository loanRepository;
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;

    @Value("${app.loan.period-days}")
    private int loanPeriodDays;

    @Value("${app.member.max-loans}")
    private int maxLoansPerMember;

    @Override
    public LoanResponse createLoan(LoanRequest request) {
        // TODO: [F-06] Step 1 — Load the member:
        //         Member member = memberRepository.findById(request.getMemberId())
        //             .orElseThrow(() -> new ResourceNotFoundException("Member", "id", request.getMemberId()))
        //
        //       Step 2 — Validate member is ACTIVE:
        //         if (member.getStatus() != MemberStatus.ACTIVE)
        //             throw new BusinessRuleException("Member account is " + member.getStatus() + " and cannot borrow books")
        //
        //       Step 3 — Check loan limit:
        //         long activeCount = loanRepository.countByMemberIdAndStatus(member.getId(), LoanStatus.ACTIVE)
        //         if (activeCount >= maxLoansPerMember)
        //             throw new BusinessRuleException("Member has reached the maximum loan limit of " + maxLoansPerMember)
        //
        //       Step 4 — Load the book:
        //         Book book = bookRepository.findById(request.getBookId())
        //             .orElseThrow(() -> new ResourceNotFoundException("Book", "id", request.getBookId()))
        //
        //       Step 5 — Check availability:
        //         if (book.getAvailableCopies() <= 0)
        //             throw new BusinessRuleException("No copies of '" + book.getTitle() + "' are currently available")
        //
        //       Step 6 — Decrement available copies and save book:
        //         book.setAvailableCopies(book.getAvailableCopies() - 1)
        //         bookRepository.save(book)
        //
        //       Step 7 — Create and save the loan:
        //         LocalDate today = LocalDate.now()
        //         Loan loan = Loan.builder()
        //             .book(book)
        //             .member(member)
        //             .loanDate(today)
        //             .dueDate(today.plusDays(loanPeriodDays))
        //             .status(LoanStatus.ACTIVE)
        //             .build()
        //         return toResponse(loanRepository.save(loan))
        throw new UnsupportedOperationException("F-06 not implemented yet — see features/loan-management/feature.md");
    }

    @Override
    public LoanResponse returnBook(Long loanId) {
        // TODO: [F-07] Load the loan:
        //         Loan loan = loanRepository.findById(loanId)
        //             .orElseThrow(() -> new ResourceNotFoundException("Loan", "id", loanId))
        //
        //       Guard against double-return:
        //         if (loan.getStatus() == LoanStatus.RETURNED)
        //             throw new BusinessRuleException("This loan has already been returned")
        //
        //       Mark as returned:
        //         loan.setReturnDate(LocalDate.now())
        //         loan.setStatus(LoanStatus.RETURNED)
        //         loanRepository.save(loan)
        //
        //       Increment available copies:
        //         Book book = loan.getBook()
        //         book.setAvailableCopies(book.getAvailableCopies() + 1)
        //         bookRepository.save(book)
        //
        //       return toResponse(loan)
        throw new UnsupportedOperationException("F-07 not implemented yet — see features/loan-management/feature.md");
    }

    @Override
    public List<LoanResponse> getOverdueLoans() {
        // TODO: [F-08] Call loanRepository.findOverdueLoans(LocalDate.now())
        //       Map each result to LoanResponse using toResponse()
        //       Return the list
        throw new UnsupportedOperationException("F-08 not implemented yet — see features/loan-management/feature.md");
    }

    // ─── Private mapper ────────────────────────────────────────────────────────
    private LoanResponse toResponse(Loan loan) {
        long daysOverdue = 0;
        if (loan.getStatus() == LoanStatus.ACTIVE && loan.getDueDate().isBefore(LocalDate.now())) {
            daysOverdue = ChronoUnit.DAYS.between(loan.getDueDate(), LocalDate.now());
        }
        return LoanResponse.builder()
                .id(loan.getId())
                .memberId(loan.getMember().getId())
                .memberName(loan.getMember().getFirstName() + " " + loan.getMember().getLastName())
                .bookId(loan.getBook().getId())
                .bookTitle(loan.getBook().getTitle())
                .bookIsbn(loan.getBook().getIsbn())
                .loanDate(loan.getLoanDate())
                .dueDate(loan.getDueDate())
                .returnDate(loan.getReturnDate())
                .status(loan.getStatus())
                .daysOverdue(daysOverdue)
                .build();
    }
}
