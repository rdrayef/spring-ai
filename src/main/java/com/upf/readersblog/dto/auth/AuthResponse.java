package com.upf.readersblog.dto.auth;

import com.upf.readersblog.dto.user.UserProfileDto;

public record AuthResponse(
        String token,
        UserProfileDto user
) {
}
