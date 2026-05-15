package com.upf.readersblog.dto.library;

import com.upf.readersblog.entity.enums.LibraryStatus;
import jakarta.validation.constraints.NotNull;

public record LibraryEntryRequest(
        @NotNull Long bookId,
        @NotNull LibraryStatus status
) {
}
