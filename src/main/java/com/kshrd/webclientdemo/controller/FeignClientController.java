package com.kshrd.webclientdemo.controller;

import com.kshrd.webclientdemo.dto.request.UserRequest;
import com.kshrd.webclientdemo.dto.response.UserResponse;
import com.kshrd.webclientdemo.service.FeignClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/feign-client")
public class FeignClientController {
    private final FeignClientService feignClientService;

    @GetMapping("/users")
    public ResponseEntity<List<UserResponse>> getAllUser() {
        return ResponseEntity.ok(feignClientService.getAllUsers());
    }

    @PostMapping("/users")
    public ResponseEntity<UserResponse> createUsers(@RequestBody UserRequest userRequest) {
        return ResponseEntity.ok(feignClientService.createUsers(userRequest));
    }

}
