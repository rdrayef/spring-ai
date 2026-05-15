package com.upf.readersblog.dto.list;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ReadingListRequest(
        @NotBlank @Size(max = 120) String name,
        @Size(max = 1000) String description,
        boolean isPublic
) {
}
