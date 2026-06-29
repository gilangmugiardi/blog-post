package com.blogpost.blog_post.controller;

import com.blogpost.blog_post.dto.request.UserLoginRequest;
import com.blogpost.blog_post.dto.request.UserRegisterRequest;
import com.blogpost.blog_post.dto.response.ApiResponse;
import com.blogpost.blog_post.dto.response.UserResponse;
import com.blogpost.blog_post.service.UserService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    @SecurityRequirement(name = "")
    public ResponseEntity<ApiResponse<UserResponse>> register(@Valid @RequestBody UserRegisterRequest userRegisterRequest) {
        UserResponse userResponse = userService.register(userRegisterRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.<UserResponse>builder().success(true).message("User registered successfully").data(userResponse).build());
    }

    @PostMapping("/login")
    @SecurityRequirement(name = "")
    public ResponseEntity<ApiResponse<Map<String, String>>> login(@Valid @RequestBody UserLoginRequest userLoginRequest) {
        String token = userService.login(userLoginRequest);
        if (ObjectUtils.isEmpty(token)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(ApiResponse.<Map<String, String>>builder().success(false).message("Invalid login credentials").build());
        }
        return ResponseEntity.ok(ApiResponse.<Map<String, String>>builder().success(true).message("Logged in successfully").data(Map.of("token", token)).build());
    }

}
