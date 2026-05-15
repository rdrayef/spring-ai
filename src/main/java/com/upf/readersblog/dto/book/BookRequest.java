package com.upf.readersblog.dto.book;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record BookRequest(
        @NotBlank @Size(max = 180) String title,
        @NotBlank @Size(max = 180) String author,
        @Size(max = 80) String genre,
        @Size(max = 2000) String description,
        Integer publishedYear
) {
}
