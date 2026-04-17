package com.Students.Students.Config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class AppConfig {
    @Bean
    @LoadBalanced // ¡Importante! Permite usar el nombre del servicio (COURSES-SERVICE)
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}