package com.upf.readersblog.dto.user;

import com.upf.readersblog.entity.enums.Role;

import java.time.LocalDateTime;
import java.util.Set;

public record UserProfileDto(
        Long id,
        String username,
        String email,
        String bio,
        Set<String> favoriteGenres,
        String profilePhotoPath,
        Role role,
        long followersCount,
        long followingCount,
        boolean followedByCurrentUser,
        LocalDateTime createdAt
) {
}
