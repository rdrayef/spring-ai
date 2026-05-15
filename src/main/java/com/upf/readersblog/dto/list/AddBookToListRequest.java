package com.upf.readersblog.dto.list;

import jakarta.validation.constraints.NotNull;

public record AddBookToListRequest(@NotNull Long bookId) {
}
