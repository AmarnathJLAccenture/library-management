# FEAT-001 — Book Management

**Status:** 🔴 TODO  
**Priority:** High — implement first, Loans depend on this

## User Stories
- As a librarian, I want to see all books so I know what's in the catalog
- As a librarian, I want to add a new book so members can borrow it
- As a librarian, I want to look up a specific book by ID to check its availability
- As a librarian, I want to search books by title or author to find what a member wants

## Acceptance Criteria
1. GET /api/books returns all books with availableCopies shown
2. POST /api/books creates a book; availableCopies = totalCopies on creation
3. Duplicate ISBN returns HTTP 409 with a clear message
4. GET /api/books/{id} returns 404 if the book doesn't exist
5. GET /api/books/search?q=gatsby returns books matching title or author (case-insensitive)
6. Frontend BooksPage displays the book list (not empty state) once F-01 is done

## Out of Scope (v1)
- Edit or delete a book
- Author as a separate entity (just a string field for now)
- Book cover images

---

## Backend Tasks

- [ ] F-01: `BookController.getAllBooks()` — GET /api/books
      File: `controller/BookController.java`

- [ ] F-02: `BookController.getBookById()` — GET /api/books/{id}
      File: `controller/BookController.java`

- [ ] F-03: `BookController.createBook()` — POST /api/books
      File: `controller/BookController.java`

- [ ] F-10: `BookController.searchBooks()` — GET /api/books/search?q=
      File: `controller/BookController.java`

- [ ] F-01: Implement `BookServiceImpl.getAllBooks()`
      File: `service/impl/BookServiceImpl.java`

- [ ] F-02: Implement `BookServiceImpl.getBookById()` — throw ResourceNotFoundException if missing
      File: `service/impl/BookServiceImpl.java`

- [ ] F-03: Implement `BookServiceImpl.createBook()` — check ISBN uniqueness, set availableCopies = totalCopies
      File: `service/impl/BookServiceImpl.java`

- [ ] F-10: Implement `BookServiceImpl.searchBooks()` — case-insensitive title/author search
      File: `service/impl/BookServiceImpl.java`

- [ ] Add `findByIsbnContainingIgnoreCaseOrAuthorContainingIgnoreCase()` to BookRepository
      File: `repository/BookRepository.java`

## Frontend Tasks

- [ ] F-01: Implement `useBooks.fetchBooks()` — call API, populate state
      File: `src/hooks/useBooks.js`

- [ ] F-01: Replace EmptyState in BooksPage with a books table
      File: `src/pages/BooksPage.jsx`

- [ ] F-03: Add "Add Book" button + modal form on BooksPage
      File: `src/pages/BooksPage.jsx`

- [ ] F-10: Add search input to BooksPage
      File: `src/pages/BooksPage.jsx`
