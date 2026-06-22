# FEAT-003 — Loan Management

**Status:** 🔴 TODO  
**Priority:** Critical — the core library workflow  
**Depends on:** FEAT-001 (books must exist), FEAT-002 (members must exist)

## User Stories
- As a librarian, I want to check out a book to a member so the transaction is recorded
- As a librarian, I want to process a return so the book becomes available again
- As a librarian, I want to see all overdue loans so I can follow up with members
- As a librarian, I want the dashboard to show key stats at a glance

## Acceptance Criteria
1. POST /api/loans creates a loan; dueDate = loanDate + 14 days
2. Creating a loan decrements book.availableCopies by 1
3. If availableCopies = 0 → HTTP 422 "No copies available"
4. If member has 3+ active loans → HTTP 422 "Loan limit reached"
5. If member is SUSPENDED → HTTP 422 "Member is suspended"
6. PUT /api/loans/{id}/return sets returnDate, status=RETURNED, increments availableCopies
7. Returning an already-returned loan → HTTP 422
8. GET /api/loans/overdue returns ACTIVE loans where dueDate < today
9. GET /api/dashboard/stats returns totalBooks, totalMembers, activeLoans, overdueLoans

## Out of Scope (v1)
- Fine collection / payment
- Email notifications
- Loan renewal

---

## Backend Tasks

- [ ] F-06: `LoanController.createLoan()` — POST /api/loans
      File: `controller/LoanController.java`

- [ ] F-07: `LoanController.returnBook()` — PUT /api/loans/{id}/return
      File: `controller/LoanController.java`

- [ ] F-08: `LoanController.getOverdueLoans()` — GET /api/loans/overdue
      File: `controller/LoanController.java`

- [ ] F-09: `DashboardController.getStats()` — GET /api/dashboard/stats
      File: `controller/DashboardController.java`

- [ ] F-06: Implement `LoanServiceImpl.createLoan()` — enforce all 3 business rules
      File: `service/impl/LoanServiceImpl.java`

- [ ] F-07: Implement `LoanServiceImpl.returnBook()` — update loan + book
      File: `service/impl/LoanServiceImpl.java`

- [ ] F-08: Implement `LoanServiceImpl.getOverdueLoans()` — query by status + dueDate
      File: `service/impl/LoanServiceImpl.java`

- [ ] F-09: Implement `DashboardServiceImpl.getStats()` — aggregate counts
      File: `service/impl/DashboardServiceImpl.java`

- [ ] Add `findByStatusAndDueDateBefore()` to LoanRepository
      File: `repository/LoanRepository.java`

- [ ] Add `countByMemberIdAndStatus()` to LoanRepository
      File: `repository/LoanRepository.java`

## Frontend Tasks

- [ ] F-06/07/08: Implement `useLoans` hook
      File: `src/hooks/useLoans.js`

- [ ] F-08: LoansPage shows overdue loans table
      File: `src/pages/LoansPage.jsx`

- [ ] F-09: DashboardPage shows real stats from API (replace "—" placeholders)
      File: `src/pages/DashboardPage.jsx`
