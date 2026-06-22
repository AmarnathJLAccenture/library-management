package com.libraryms.service.impl;

import com.libraryms.exception.BusinessRuleException;
import com.libraryms.exception.ResourceNotFoundException;
import com.libraryms.model.dto.request.BookRequest;
import com.libraryms.model.dto.response.BookResponse;
import com.libraryms.model.entity.Book;
import com.libraryms.repository.BookRepository;
import com.libraryms.service.BookService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    @Override
    public List<BookResponse> getAllBooks() {
        // TODO: [F-01] Fetch all books from bookRepository.findAll()
        //       Map each Book entity to BookResponse using toResponse()
        //       Return the mapped list
        throw new UnsupportedOperationException("F-01 not implemented yet — see features/book-management/feature.md");
    }

    @Override
    public BookResponse getBookById(Long id) {
        // TODO: [F-02] Find book by id using bookRepository.findById(id)
        //       If not found, throw: new ResourceNotFoundException("Book", "id", id)
        //       Map the found Book to BookResponse using toResponse()
        throw new UnsupportedOperationException("F-02 not implemented yet — see features/book-management/feature.md");
    }

    @Override
    public BookResponse createBook(BookRequest request) {
        // TODO: [F-03] Check for duplicate ISBN:
        //         if (bookRepository.existsByIsbn(request.getIsbn()))
        //             throw new BusinessRuleException("A book with ISBN '" + request.getIsbn() + "' already exists")
        //
        //       Build and save the Book entity:
        //         Book book = Book.builder()
        //             .isbn(request.getIsbn())
        //             .title(request.getTitle())
        //             .author(request.getAuthor())
        //             .publishedYear(request.getPublishedYear())
        //             .totalCopies(request.getTotalCopies())
        //             .availableCopies(request.getTotalCopies())  ← same as total on creation
        //             .build();
        //         Book saved = bookRepository.save(book);
        //
        //       Return toResponse(saved)
        throw new UnsupportedOperationException("F-03 not implemented yet — see features/book-management/feature.md");
    }

    @Override
    public List<BookResponse> searchBooks(String query) {
        // TODO: [F-10] Call:
        //         bookRepository.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(query, query)
        //       Map results to BookResponse list and return
        throw new UnsupportedOperationException("F-10 not implemented yet — see features/book-management/feature.md");
    }

    // ─── Private mapper ────────────────────────────────────────────────────────
    // TODO: [F-01] Implement this mapper — called by all methods above
    private BookResponse toResponse(Book book) {
        return BookResponse.builder()
                .id(book.getId())
                .isbn(book.getIsbn())
                .title(book.getTitle())
                .author(book.getAuthor())
                .publishedYear(book.getPublishedYear())
                .totalCopies(book.getTotalCopies())
                .availableCopies(book.getAvailableCopies())
                .build();
    }
}
