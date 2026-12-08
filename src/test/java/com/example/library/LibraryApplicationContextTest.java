package com.example.library;

import com.example.library.book.repository.BookRepository;
import com.example.library.book.service.BookService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
class LibraryApplicationContextTest {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private BookService bookService;

    @Test
    void applicationWiresAllLayersAndCreatesTheSchema() {
        assertThat(bookService).isNotNull();
        assertThat(bookRepository.count()).isZero();
    }
}
