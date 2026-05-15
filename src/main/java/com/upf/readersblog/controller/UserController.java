package com.upf.readersblog.controller;

import com.upf.readersblog.dto.user.UpdateProfileRequest;
import com.upf.readersblog.dto.user.UserProfileDto;
import com.upf.readersblog.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/me")
    public UserProfileDto getMyProfile() {
        return userService.getCurrentProfile();
    }

    @PatchMapping("/me")
    public UserProfileDto updateMyProfile(@Valid @RequestBody UpdateProfileRequest request) {
        return userService.updateCurrentProfile(request);
    }

    @PostMapping(value = "/me/photo", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public UserProfileDto uploadPhoto(@RequestParam("file") MultipartFile file) {
        return userService.uploadProfilePhoto(file);
    }

    @GetMapping("/{userId}/public")
    public UserProfileDto getPublicProfile(@PathVariable Long userId) {
        return userService.getPublicProfile(userId);
    }

    @PostMapping("/{userId}/follow")
    public UserProfileDto follow(@PathVariable Long userId) {
        return userService.followUser(userId);
    }

    @PostMapping("/{userId}/unfollow")
    public UserProfileDto unfollow(@PathVariable Long userId) {
        return userService.unfollowUser(userId);
    }

    @GetMapping("/{userId}/followers")
    public List<UserProfileDto> followers(@PathVariable Long userId) {
        return userService.getFollowers(userId);
    }

    @GetMapping("/{userId}/following")
    public List<UserProfileDto> following(@PathVariable Long userId) {
        return userService.getFollowing(userId);
    }
}
