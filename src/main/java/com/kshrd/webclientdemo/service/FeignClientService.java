package com.kshrd.webclientdemo.service;

import com.kshrd.webclientdemo.dto.request.UserRequest;
import com.kshrd.webclientdemo.dto.response.UserResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@FeignClient(name = "userClient", url = "https://68b3ee5a45c90167876f2508.mockapi.io/mockapi")
public interface FeignClientService {
    @GetMapping("/users")
    List<UserResponse> getAllUsers();

    @PostMapping("/users")
    UserResponse createUsers(UserRequest userRequest);
}
