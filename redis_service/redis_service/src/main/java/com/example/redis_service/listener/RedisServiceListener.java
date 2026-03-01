package com.example.redis_service.listener;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class RedisServiceListener {

    @KafkaListener(topics = "kv-topic", groupId = "redis-service-group")
    public void listen(String message) {
        // Print message received from frontend
        System.out
                .println("================================================Redis service received message: " + message);

        // Later, you can parse it and store in Redis
    }
}