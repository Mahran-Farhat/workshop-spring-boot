package com.example.library.book.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CreateBookRequest(
        @NotBlank @Size(max = 200) String title,
        @NotBlank @Size(max = 120) String author,
        @NotBlank @Pattern(regexp = "\\d{13}",
                message = "must contain exactly 13 digits") String isbn,
        @NotBlank @Size(max = 80) String category,
        @Min(1450) @Max(2100) int publicationYear,
        @NotNull Boolean available
) {
}
