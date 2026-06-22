package com.libraryms.service;

import com.libraryms.model.dto.request.LoanRequest;
import com.libraryms.model.dto.response.LoanResponse;

import java.util.List;

public interface LoanService {

    /**
     * F-06: Check out a book to a member.
     * Rules enforced:
     *   - Book must exist and have availableCopies > 0
     *   - Member must exist and be ACTIVE
     *   - Member must have fewer than max-loans active loans
     */
    LoanResponse createLoan(LoanRequest request);

    /**
     * F-07: Process a book return.
     * Updates: status=RETURNED, returnDate=today, increments availableCopies
     */
    LoanResponse returnBook(Long loanId);

    /** F-08: Return all ACTIVE loans where dueDate < today */
    List<LoanResponse> getOverdueLoans();
}
