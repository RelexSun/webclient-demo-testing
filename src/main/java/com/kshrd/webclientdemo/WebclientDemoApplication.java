package com.kshrd.webclientdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class WebclientDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(WebclientDemoApplication.class, args);
    }

}
