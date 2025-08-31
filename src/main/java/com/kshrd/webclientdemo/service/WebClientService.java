package com.kshrd.webclientdemo.service;

import com.kshrd.webclientdemo.dto.request.UserRequest;
import com.kshrd.webclientdemo.dto.response.UserResponse;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

public interface WebClientService {
    List<UserResponse> getAllUsers();
    UserResponse createUsers(UserRequest userRequest);
}
