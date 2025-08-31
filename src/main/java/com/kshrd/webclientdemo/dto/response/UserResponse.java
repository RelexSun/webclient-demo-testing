package com.kshrd.webclientdemo.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserResponse {
     private Long id;
     private String name;
     private String avatar;
     private LocalDateTime createdAt;
}
