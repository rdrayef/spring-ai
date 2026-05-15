package com.upf.readersblog.dto.user;

import jakarta.validation.constraints.Size;

import java.util.Set;

public record UpdateProfileRequest(
        @Size(max = 500) String bio,
        Set<String> favoriteGenres
) {
}
