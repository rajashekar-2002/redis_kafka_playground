package com.example.redis_service.listener;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import com.example.redis_service.config.RabbitConfig;

@Service
public class RedisServiceListener {

    private final RabbitTemplate rabbitTemplate;

    public RedisServiceListener(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @KafkaListener(topics = "kv-topic", groupId = "redis-service-group")
    public void listen(String message) {
        System.out.println("Redis service received message: -----------------------------------" + message);

        String[] parts = message.split(":", 2);
        if (parts.length < 2) {
            System.err.println("Invalid message format, skipping: " + message);
            return;
        }

        String key = parts[0].trim();
        String value = parts[1].trim();
        String rabbitMessage = key + ":" + value;

        rabbitTemplate.convertAndSend(RabbitConfig.REDIS_QUEUE, rabbitMessage);
        rabbitTemplate.convertAndSend(RabbitConfig.MONGO_QUEUE, rabbitMessage);

        System.out.println("Sent to RabbitMQ queues: ----------------------------" + rabbitMessage);
    }
}