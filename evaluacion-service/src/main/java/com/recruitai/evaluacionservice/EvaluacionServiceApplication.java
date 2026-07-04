package com.recruitai.evaluacionservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class EvaluacionServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(EvaluacionServiceApplication.class, args);
    }
}
