package com.audit.auditframework.controller;

import com.audit.auditframework.annotation.Auditable;
import com.audit.auditframework.dto.ApiResponse;
import com.audit.auditframework.dto.LoginRequest;
import com.audit.auditframework.dto.UserRegistrationRequest;
import com.audit.auditframework.dto.UserResponse;
import com.audit.auditframework.service.UserService;
import com.audit.auditframework.util.ResponseUtil;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    @Auditable(
        module = "USER",
        action = "REGISTER"
    )
    public ResponseEntity<ApiResponse<UserResponse>> registerUser(
            @Valid @RequestBody UserRegistrationRequest request) {

        UserResponse response = userService.registerUser(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ResponseUtil.success(
                        response,
                        "User Registered Successfully"));
    }


    @PostMapping("/login")
     @Auditable(
        module = "USER",
        action = "LOGIN"
    )
    public ResponseEntity<ApiResponse<String>> loginUser(
            @Valid @RequestBody LoginRequest request) {

        String response = userService.loginUser(request);

        return ResponseEntity.ok(
                ResponseUtil.success(response,
                        "Login Successful"));
    }

    @GetMapping("/profile/{username}")
        @Auditable(
                module = "USER",
                action = "VIEW_PROFILE"
        )
    public ResponseEntity<ApiResponse<UserResponse>> getProfile(
            @PathVariable String username) {

        UserResponse response = userService.getUserProfile(username);

        return ResponseEntity.ok(
                ResponseUtil.success(response,
                        "Profile fetched successfully"));
    }

}