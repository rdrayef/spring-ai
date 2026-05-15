package com.upf.readersblog.mapper;

import com.upf.readersblog.dto.user.UserProfileDto;
import com.upf.readersblog.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserProfileDto toDto(User user, User currentUser) {
        boolean followedByCurrentUser = currentUser != null && user.getFollowers().stream()
                .anyMatch(follower -> follower.getId().equals(currentUser.getId()));

        return new UserProfileDto(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getBio(),
                user.getFavoriteGenres(),
                user.getProfilePhotoPath(),
                user.getRole(),
                user.getFollowers().size(),
                user.getFollowing().size(),
                followedByCurrentUser,
                user.getCreatedAt()
        );
    }
}
