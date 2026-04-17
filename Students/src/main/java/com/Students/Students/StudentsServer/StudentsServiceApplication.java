package com.Students.Students.StudentsServer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient // Se registra en el servidor de descubrimiento (Eureka)
public class StudentsServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(StudentsServiceApplication.class, args);
    }
}