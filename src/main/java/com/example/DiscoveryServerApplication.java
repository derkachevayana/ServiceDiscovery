package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class DiscoveryServerApplication {
    public static void main(String[] args) {
        SpringApplication.run(DiscoveryServerApplication.class, args);
        System.out.println("=".repeat(60));
        System.out.println("✅ Eureka Discovery Server запущен успешно!");
        System.out.println("=".repeat(60));
        System.out.println("🔍 Сервисы будут регистрироваться по адресам:");
        System.out.println("  • User Service: http://localhost:8081");
        System.out.println("  • Notification Service: http://localhost:8082");
        System.out.println("  • API Gateway: http://localhost:8090");
        System.out.println("=".repeat(60));
        System.out.println("📋 Dashboard: http://localhost:8761");
        System.out.println("=".repeat(60));

    }
}
