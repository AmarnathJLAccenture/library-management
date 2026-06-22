package com.libraryms.model.dto.response;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookResponse {
    private Long id;
    private String isbn;
    private String title;
    private String author;
    private Integer publishedYear;
    private Integer totalCopies;
    private Integer availableCopies;
}
