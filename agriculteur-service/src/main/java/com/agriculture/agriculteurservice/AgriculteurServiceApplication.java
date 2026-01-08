package com.agriculture.agriculteurservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class AgriculteurServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(AgriculteurServiceApplication.class, args);
    }
}