package com.kshrd.webclientdemo.service.implementation;

import com.kshrd.webclientdemo.dto.response.UserResponse;
import com.kshrd.webclientdemo.service.RestTemplateService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RestTemplateServiceImpl implements RestTemplateService {
    private final RestTemplate restTemplate;

    @Override
    public List<UserResponse> getAllUsers() {
        return List.of();
    }
}
