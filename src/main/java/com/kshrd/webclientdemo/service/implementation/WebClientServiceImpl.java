package com.kshrd.webclientdemo.service.implementation;

import com.kshrd.webclientdemo.dto.request.UserRequest;
import com.kshrd.webclientdemo.dto.response.UserResponse;
import com.kshrd.webclientdemo.service.WebClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
public class WebClientServiceImpl implements WebClientService {

    private final WebClient webClient =WebClient.create("https://68b3ee5a45c90167876f2508.mockapi.io/mockapi");

    @Override
    public List<UserResponse> getAllUsers() {
        return webClient.get()
                .uri("/users")
                .retrieve()
                .bodyToFlux(UserResponse.class)
                .collectList()
                .block();
    }

    @Override
    public UserResponse createUsers(UserRequest user) {
        return webClient.post()
                .uri("/users")
                .bodyValue(user)
                .retrieve()
                .bodyToMono(UserResponse.class)
                .block();
    }
}
