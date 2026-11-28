package com.example.kafka_spring_lab;

import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LabRunner {

    @Bean
    ApplicationRunner run(OrderEventProducer producer) {
        return args -> {
            producer.send("user-100", "{\"orderId\" : 101, \"status\": \"CREATED\"}");
            producer.send("user-100", "{\"orderId\" : 101, \"status\": \"PAID\"}");
            producer.send("user-200", "{\"orderId\" : 102, \"status\": \"CREATED\"}");
        };
    }
}