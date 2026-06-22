package com.libraryms.repository;

import com.libraryms.model.entity.Loan;
import com.libraryms.model.enums.LoanStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Long> {

    // TODO: [F-06] Used to check member's active loan count before creating a loan
    long countByMemberIdAndStatus(Long memberId, LoanStatus status);

    // TODO: [F-08] Used by getOverdueLoans() — ACTIVE loans past their due date
    @Query("SELECT l FROM Loan l WHERE l.status = 'ACTIVE' AND l.dueDate < :today")
    List<Loan> findOverdueLoans(@Param("today") LocalDate today);

    // TODO: [F-09] Used by dashboard stats
    long countByStatus(LoanStatus status);
}
