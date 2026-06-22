# FEAT-002 — Member Management

**Status:** 🔴 TODO  
**Priority:** High — implement before Loans

## User Stories
- As a librarian, I want to register a new member so they can borrow books
- As a librarian, I want to see all members to find who has what books
- As a librarian, I want duplicate emails to be rejected so I don't create duplicate accounts

## Acceptance Criteria
1. POST /api/members creates a member with system-generated memberNumber (MEM-00001 format)
2. Duplicate email returns HTTP 409
3. GET /api/members returns all members with their activeLoansCount
4. New members default to ACTIVE status
5. Frontend MembersPage shows member list once F-05 is done

## Out of Scope (v1)
- Edit or delete a member
- Member status change (suspend/reinstate)
- Member login / self-service portal

---

## Backend Tasks

- [ ] F-04: `MemberController.registerMember()` — POST /api/members
      File: `controller/MemberController.java`

- [ ] F-05: `MemberController.getAllMembers()` — GET /api/members
      File: `controller/MemberController.java`

- [ ] F-04: Implement `MemberServiceImpl.registerMember()` — check email uniqueness, generate memberNumber
      File: `service/impl/MemberServiceImpl.java`

- [ ] F-05: Implement `MemberServiceImpl.getAllMembers()` — include activeLoansCount
      File: `service/impl/MemberServiceImpl.java`

## Frontend Tasks

- [ ] F-05: Implement `useMembers.fetchMembers()` — call API, populate state
      File: `src/hooks/useMembers.js`

- [ ] F-05: Replace EmptyState in MembersPage with a members table
      File: `src/pages/MembersPage.jsx`

- [ ] F-04: Add "Register Member" button + modal form on MembersPage
      File: `src/pages/MembersPage.jsx`
