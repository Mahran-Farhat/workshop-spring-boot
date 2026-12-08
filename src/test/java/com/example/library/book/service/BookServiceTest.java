package com.example.library.book.service;

import com.example.library.book.dto.CreateBookRequest;
import com.example.library.book.entity.Book;
import com.example.library.book.repository.BookRepository;
import com.example.library.common.exception.DuplicateResourceException;
import com.example.library.common.exception.ResourceNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    @Test
    void createsBookWhenIsbnIsNew() {
        CreateBookRequest request = new CreateBookRequest(
                "Domain-Driven Design", "Eric Evans", "9780321125217",
                "Software", 2003, true);
        when(bookRepository.existsByIsbn(request.isbn())).thenReturn(false);
        when(bookRepository.save(org.mockito.ArgumentMatchers.any(Book.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        assertThat(bookService.create(request).isbn()).isEqualTo(request.isbn());
        verify(bookRepository).save(org.mockito.ArgumentMatchers.any(Book.class));
    }

    @Test
    void rejectsDuplicateIsbn() {
        CreateBookRequest request = new CreateBookRequest(
                "Duplicate", "Author", "9781234567890", "Software", 2020, true);
        when(bookRepository.existsByIsbn(request.isbn())).thenReturn(true);

        assertThatThrownBy(() -> bookService.create(request))
                .isInstanceOf(DuplicateResourceException.class);
    }

    @Test
    void reportsMissingBook() {
        when(bookRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> bookService.getById(99L))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
