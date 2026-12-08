package com.example.library.book.service;

import com.example.library.book.dto.BookResponse;
import com.example.library.book.dto.CreateBookRequest;
import com.example.library.book.dto.UpdateBookRequest;
import com.example.library.book.entity.Book;
import com.example.library.book.mapper.BookMapper;
import com.example.library.book.repository.BookRepository;
import com.example.library.common.exception.DuplicateResourceException;
import com.example.library.common.exception.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
//@Transactional(readOnly = true)
public class BookService {

    private static final Set<String> SORTABLE_FIELDS =
            Set.of("id", "title", "author", "category", "publicationYear", "available");

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public Page<BookResponse> list(String query, String category, int page,
                                   int size, String sortBy, String direction) {
        Pageable pageable = PageRequest.of(page, Math.min(size, 50),
                Sort.by(Sort.Direction.fromString(direction), safeSortField(sortBy)));

        Page<Book> books;
        if (query != null && !query.isBlank()) {
            books = bookRepository.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(
                    query, query, pageable);
        } else if (category != null && !category.isBlank()) {
            books = bookRepository.findByCategoryIgnoreCase(category, pageable);
        } else {
            books = bookRepository.findAll(pageable);
        }
        return books.map(BookMapper::toResponse);
    }

    public BookResponse getById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book " + id + " not found"));
        return BookMapper.toResponse(book);
    }

    public BookResponse getByIsbn(String isbn) {
        Book book = bookRepository.findByIsbn(isbn)
                .orElseThrow(() -> new ResourceNotFoundException("Book with ISBN " + isbn + " not found"));
        return BookMapper.toResponse(book);
    }

    @Transactional
    public BookResponse create(CreateBookRequest request) {
        // check if a book with the same ISBN already exists
        if (bookRepository.existsByIsbn(request.isbn())) {
            throw new DuplicateResourceException("A book with ISBN " +
                    request.isbn() + " already exists");
        }

        Book book = new Book(request.title(), request.author(), request.isbn(),
                request.category(), request.publicationYear(), request.available());
        Book savedBook = bookRepository.save(book);
        return BookMapper.toResponse(savedBook);
    }

    @Transactional
    public BookResponse update(Long id, UpdateBookRequest request) {
        Book book = findById(id);
        bookRepository.findByIsbn(request.isbn())
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new DuplicateResourceException(
                            "A book with ISBN " + request.isbn() + " already exists");
                });

        book.update(request.title(), request.author(), request.isbn(),
                request.category(), request.publicationYear(), request.available());
        return BookMapper.toResponse(book);
    }

    @Transactional
    public void delete(Long id) {
        Book book = findById(id);
        bookRepository.delete(book);
    }

    private Book findById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book " + id + " not found"));
    }

    private String safeSortField(String sortBy) {
        if (!SORTABLE_FIELDS.contains(sortBy)) {
            throw new IllegalArgumentException(
                    "sortBy must be one of: " + String.join(", ", SORTABLE_FIELDS));
        }
        return sortBy;
    }
}
