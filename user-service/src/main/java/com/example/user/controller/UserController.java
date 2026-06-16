package com.example.user.controller;

import com.example.user.dto.ApiResponse;
import com.example.user.dto.UserResponseDTO;
import com.example.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping
    public com.example.user.dto.PageResponse<UserResponseDTO> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return userService.getAllUsers(page, size);
    }

    @GetMapping("/{id}")
    public ApiResponse<UserResponseDTO> getUserById(@org.springframework.web.bind.annotation.PathVariable Long id) {
        return ApiResponse.success(userService.getUserById(id));
    }
}
