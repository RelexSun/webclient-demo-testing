package com.kshrd.webclientdemo.controller;

import com.kshrd.webclientdemo.dto.request.UserRequest;
import com.kshrd.webclientdemo.dto.response.UserResponse;
import com.kshrd.webclientdemo.service.WebClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/v1/web-client")
@RequiredArgsConstructor
@RestController
public class WebClientController {
    private final WebClientService webClientService;

    @GetMapping("/users")
    public ResponseEntity<List<UserResponse>> getAllUser() {
        return ResponseEntity.ok(webClientService.getAllUsers());
    }

    @PostMapping("/users")
    public ResponseEntity<UserResponse> createUsers(@RequestBody UserRequest userRequest) {
        return ResponseEntity.ok(webClientService.createUsers(userRequest));
    }
}
