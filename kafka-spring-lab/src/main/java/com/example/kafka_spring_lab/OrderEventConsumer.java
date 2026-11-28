package com.example.kafka_spring_lab;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Component
public class OrderEventConsumer{
    
    @KafkaListener(topics = "order-events", groupId = "order-event-group-v2")
    public void listen(
        @Payload String message,
        @Header(KafkaHeaders.RECEIVED_KEY) String key,
        @Header(KafkaHeaders.RECEIVED_PARTITION) int partition,
        @Header(KafkaHeaders.OFFSET) long offset
    ) {
        String threadName = Thread.currentThread().getName();
        System.out.printf("수신 [%s] -> partition=%d, offset=%d, key=%s, payload=%s%n", threadName, partition, offset, key, message);
    }
}