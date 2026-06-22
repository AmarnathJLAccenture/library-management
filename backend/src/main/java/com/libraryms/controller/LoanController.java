package com.libraryms.controller;

import com.libraryms.model.dto.request.LoanRequest;
import com.libraryms.model.dto.response.LoanResponse;
import com.libraryms.service.LoanService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
@RequiredArgsConstructor
@Tag(name = "Loans", description = "Manage book checkouts and returns")
public class LoanController {

    private final LoanService loanService;

    @PostMapping
    @Operation(
        summary = "Check out a book",
        description = "Creates a loan for a member. Enforces: availability, member status, and loan limit rules."
    )
    @ApiResponse(responseCode = "201", description = "Loan created")
    @ApiResponse(responseCode = "404", description = "Member or Book not found")
    @ApiResponse(responseCode = "422", description = "Business rule violation — see message")
    public ResponseEntity<LoanResponse> createLoan(@Valid @RequestBody LoanRequest request) {
        // TODO: [F-06] return ResponseEntity.status(HttpStatus.CREATED).body(loanService.createLoan(request));
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/{id}/return")
    @Operation(summary = "Return a book", description = "Closes the loan and makes the book available again.")
    @ApiResponse(responseCode = "200", description = "Book returned")
    @ApiResponse(responseCode = "404", description = "Loan not found")
    @ApiResponse(responseCode = "422", description = "Loan already returned")
    public ResponseEntity<LoanResponse> returnBook(@PathVariable Long id) {
        // TODO: [F-07] return ResponseEntity.ok(loanService.returnBook(id));
        return ResponseEntity.ok().build();
    }

    @GetMapping("/overdue")
    @Operation(summary = "List overdue loans", description = "Returns all active loans where the due date has passed.")
    @ApiResponse(responseCode = "200", description = "Overdue loans retrieved")
    public ResponseEntity<List<LoanResponse>> getOverdueLoans() {
        // TODO: [F-08] return ResponseEntity.ok(loanService.getOverdueLoans());
        return ResponseEntity.ok(List.of());
    }
}
