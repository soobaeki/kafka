
package com.example.kafka_spring_lab;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class OrderEventProducer {
    private static final String TOPIC = "order-events";
    private final KafkaTemplate<String, String> kafkaTemplate;

    public OrderEventProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void send(String key, String payload) {
        kafkaTemplate.send(TOPIC, key, payload).whenComplete((result, ex) -> {
            if(ex != null) {
                System.err.println("전송 실패: " + ex.getMessage());
                return;
            }

            var meta = result.getRecordMetadata();
            System.out.printf("전송 성공 -> topic=%s, partition=%d, offset=%d, key=%s%n", meta.topic(), meta.partition(), meta.offset(), key);
        });
    }
}