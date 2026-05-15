package com.upf.readersblog.service;

import com.upf.readersblog.config.AppProperties;
import com.upf.readersblog.dto.user.UpdateProfileRequest;
import com.upf.readersblog.dto.user.UserProfileDto;
import com.upf.readersblog.entity.User;
import com.upf.readersblog.exception.BadRequestException;
import com.upf.readersblog.exception.ResourceNotFoundException;
import com.upf.readersblog.mapper.UserMapper;
import com.upf.readersblog.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final AuthenticatedUserService authenticatedUserService;
    private final AppProperties appProperties;

    public UserProfileDto getCurrentProfile() {
        User currentUser = getDetailedCurrentUser();
        return userMapper.toDto(currentUser, currentUser);
    }

    public UserProfileDto updateCurrentProfile(UpdateProfileRequest request) {
        User user = authenticatedUserService.getCurrentUser();
        user.setBio(request.bio());
        user.setFavoriteGenres(request.favoriteGenres() == null ? user.getFavoriteGenres() : request.favoriteGenres());
        User savedUser = userRepository.save(user);
        return userMapper.toDto(reloadUser(savedUser.getId()), savedUser);
    }

    public UserProfileDto uploadProfilePhoto(MultipartFile file) {
        if (file.isEmpty()) {
            throw new BadRequestException("Profile photo file is empty");
        }

        User user = authenticatedUserService.getCurrentUser();
        String originalName = StringUtils.cleanPath(file.getOriginalFilename() == null ? "photo" : file.getOriginalFilename());
        String extension = originalName.contains(".") ? originalName.substring(originalName.lastIndexOf('.')) : ".jpg";
        String generatedName = UUID.randomUUID() + extension;
        Path uploadDir = Paths.get(appProperties.getUploads().getDirectory(), "profiles").toAbsolutePath().normalize();

        try {
            Files.createDirectories(uploadDir);
            Path target = uploadDir.resolve(generatedName);
            Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);
            user.setProfilePhotoPath("/uploads/profiles/" + generatedName);
            User savedUser = userRepository.save(user);
            return userMapper.toDto(reloadUser(savedUser.getId()), savedUser);
        } catch (IOException exception) {
            throw new BadRequestException("Unable to store profile photo");
        }
    }

    public UserProfileDto getPublicProfile(Long userId) {
        User target = reloadUser(userId);
        User currentUser = null;
        try {
            currentUser = authenticatedUserService.getCurrentUser();
        } catch (RuntimeException ignored) {
        }
        return userMapper.toDto(target, currentUser);
    }

    public UserProfileDto followUser(Long userId) {
        User currentUser = authenticatedUserService.getCurrentUser();
        User target = reloadUser(userId);
        if (currentUser.getId().equals(target.getId())) {
            throw new BadRequestException("You cannot follow yourself");
        }
        target.getFollowers().add(currentUser);
        userRepository.save(target);
        return userMapper.toDto(reloadUser(target.getId()), currentUser);
    }

    public UserProfileDto unfollowUser(Long userId) {
        User currentUser = authenticatedUserService.getCurrentUser();
        User target = reloadUser(userId);
        target.getFollowers().removeIf(follower -> follower.getId().equals(currentUser.getId()));
        userRepository.save(target);
        return userMapper.toDto(reloadUser(target.getId()), currentUser);
    }

    public List<UserProfileDto> getFollowers(Long userId) {
        User currentUser = authenticatedUserService.getCurrentUser();
        return reloadUser(userId).getFollowers().stream()
                .map(user -> userMapper.toDto(reloadUser(user.getId()), currentUser))
                .toList();
    }

    public List<UserProfileDto> getFollowing(Long userId) {
        User currentUser = authenticatedUserService.getCurrentUser();
        return reloadUser(userId).getFollowing().stream()
                .map(user -> userMapper.toDto(reloadUser(user.getId()), currentUser))
                .toList();
    }

    private User getDetailedCurrentUser() {
        User currentUser = authenticatedUserService.getCurrentUser();
        return reloadUser(currentUser.getId());
    }

    private User reloadUser(Long userId) {
        return userRepository.findWithDetailsById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }
}
