package com.example.library.book.dto;

import java.time.LocalDateTime;

public record BookResponse(
        Long id,
        String title,
        String author,
        String isbn,
        String category,
        int publicationYear,
        boolean available,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
