
package com.example.kafka_spring_lab;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class OrderEventProducer {
    private static final String TOPIC = "order-events";
    private final KafkaTemplate<String, Object> kafkaTemplate;

    public OrderEventProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void send(String key, OrderEvent event) {
        kafkaTemplate.send(TOPIC, key, event).whenComplete((result, ex) -> {
            if(ex != null) {
                System.err.println("전송 실패: " + ex.getMessage());
                return;
            }

            var meta = result.getRecordMetadata();
            System.out.printf("전송 성공 -> topic=%s, partition=%d, offset=%d, key=%s%n", meta.topic(), meta.partition(), meta.offset(), key);
        });
    }
}