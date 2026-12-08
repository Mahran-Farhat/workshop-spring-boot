package com.example.library.book.mapper;

import com.example.library.book.dto.BookResponse;
import com.example.library.book.entity.Book;

public final class BookMapper {

    private BookMapper() {
    }

    public static BookResponse toResponse(Book book) {
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getIsbn(),
                book.getCategory(),
                book.getPublicationYear(),
                book.isAvailable(),
                book.getCreatedAt(),
                book.getUpdatedAt()
        );
    }
}
