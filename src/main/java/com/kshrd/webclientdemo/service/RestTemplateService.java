package com.kshrd.webclientdemo.service;

import com.kshrd.webclientdemo.dto.response.UserResponse;

import java.util.List;

public interface RestTemplateService {
    List<UserResponse> getAllUsers();
}
