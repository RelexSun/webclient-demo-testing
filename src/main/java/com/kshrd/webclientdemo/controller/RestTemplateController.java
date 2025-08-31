package com.kshrd.webclientdemo.controller;

import com.kshrd.webclientdemo.dto.request.UserRequest;
import com.kshrd.webclientdemo.dto.response.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/rest")
public class RestTemplateController {
    private final RestTemplate restTemplate;
    public static String url = "https://68b3ee5a45c90167876f2508.mockapi.io/mockapi/users";

    @GetMapping("/users")
    public ResponseEntity<List<UserResponse>> getAllUsers() {

        UserResponse[] usersArray = restTemplate.getForObject(url, UserResponse[].class);
        List<UserResponse> users = Arrays.asList(usersArray);
        return ResponseEntity.ok(users);
    }

    @PostMapping("/users")
    public ResponseEntity<UserResponse> createUsers(@RequestBody UserRequest userRequest) {
        return ResponseEntity.status(HttpStatus.CREATED.value()).body(restTemplate.postForObject(url, userRequest, UserResponse.class));
    }
}
