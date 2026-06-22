package com.libraryms.service;

import com.libraryms.model.dto.request.BookRequest;
import com.libraryms.model.dto.response.BookResponse;

import java.util.List;

public interface BookService {

    /** F-01: Return all books in the catalog */
    List<BookResponse> getAllBooks();

    /** F-02: Return a single book by ID, or throw ResourceNotFoundException */
    BookResponse getBookById(Long id);

    /** F-03: Add a new book; set availableCopies = totalCopies; reject duplicate ISBN */
    BookResponse createBook(BookRequest request);

    /** F-10: Search books by title or author (case-insensitive) */
    List<BookResponse> searchBooks(String query);
}
