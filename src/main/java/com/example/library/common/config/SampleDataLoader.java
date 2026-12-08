package com.example.library.common.config;

import com.example.library.book.entity.Book;
import com.example.library.book.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.List;

@Configuration
@Profile("demo")
public class SampleDataLoader {

    @Bean
    CommandLineRunner loadDemoBooks(BookRepository repository) {
        return args -> {
            if (repository.count() > 0) {
                return;
            }
            repository.saveAll(List.of(
                    new Book("Clean Code", "Robert C. Martin", "9780132350884",
                            "Software", 2008, true),
                    new Book("Effective Java", "Joshua Bloch", "9780134685991",
                            "Software", 2018, true),
                    new Book("The Pragmatic Programmer", "Andrew Hunt and David Thomas",
                            "9780135957059", "Software", 2019, false),
                    new Book("A Brief History of Time", "Stephen Hawking", "9780553380163",
                            "Science", 1998, true),
                    new Book("The Hobbit", "J. R. R. Tolkien", "9780547928227",
                            "Fiction", 2012, true)
            ));
        };
    }
}
