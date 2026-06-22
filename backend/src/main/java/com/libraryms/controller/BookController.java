package com.libraryms.controller;

import com.libraryms.model.dto.request.BookRequest;
import com.libraryms.model.dto.response.BookResponse;
import com.libraryms.service.BookService;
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
@RequestMapping("/api/books")
@RequiredArgsConstructor
@Tag(name = "Books", description = "Manage the library book catalog")
public class BookController {

    private final BookService bookService;

    @GetMapping
    @Operation(summary = "List all books", description = "Returns every book in the catalog with availability counts.")
    @ApiResponse(responseCode = "200", description = "Books retrieved")
    public ResponseEntity<List<BookResponse>> getAllBooks() {
        // TODO: [F-01] return ResponseEntity.ok(bookService.getAllBooks());
        return ResponseEntity.ok(List.of());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get book by ID", description = "Returns a single book. 404 if not found.")
    @ApiResponse(responseCode = "200", description = "Book found")
    @ApiResponse(responseCode = "404", description = "Book not found")
    public ResponseEntity<BookResponse> getBookById(@PathVariable Long id) {
        // TODO: [F-02] return ResponseEntity.ok(bookService.getBookById(id));
        return ResponseEntity.ok().build();
    }

    @PostMapping
    @Operation(summary = "Add a new book", description = "Creates a book. availableCopies is set equal to totalCopies. Rejects duplicate ISBN.")
    @ApiResponse(responseCode = "201", description = "Book created")
    @ApiResponse(responseCode = "400", description = "Validation error")
    @ApiResponse(responseCode = "409", description = "ISBN already exists")
    public ResponseEntity<BookResponse> createBook(@Valid @RequestBody BookRequest request) {
        // TODO: [F-03] return ResponseEntity.status(HttpStatus.CREATED).body(bookService.createBook(request));
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/search")
    @Operation(summary = "Search books", description = "Case-insensitive search across title and author fields.")
    @ApiResponse(responseCode = "200", description = "Search results returned")
    public ResponseEntity<List<BookResponse>> searchBooks(@RequestParam String q) {
        // TODO: [F-10] return ResponseEntity.ok(bookService.searchBooks(q));
        return ResponseEntity.ok(List.of());
    }
}
