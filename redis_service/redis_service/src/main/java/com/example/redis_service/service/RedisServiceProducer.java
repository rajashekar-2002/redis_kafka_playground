package com.example.redis_service.service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.data.redis.core.StringRedisTemplate;

import java.util.Set;

@Service
public class RedisServiceProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final StringRedisTemplate redisTemplate;

    public RedisServiceProducer(KafkaTemplate<String, String> kafkaTemplate,
            StringRedisTemplate redisTemplate) {
        this.kafkaTemplate = kafkaTemplate;
        this.redisTemplate = redisTemplate;
    }

    private static final String TOPIC = "kv-topic";

    // Send a single key-value to Kafka (prefixed with REDIS:)
    public void sendToFrontend(String key, String value) {
        String message = "REDIS:" + key + ":" + value;
        kafkaTemplate.send(TOPIC, message);
        System.out.println("Sent to frontend via Kafka: " + message);
    }

    // Fetch all Redis keys and send them to frontend
    public void sendAllKeysToFrontend() {
        Set<String> keys = redisTemplate.keys("*");
        if (keys != null) {
            for (String key : keys) {
                String value = redisTemplate.opsForValue().get(key);
                sendToFrontend(key, value);
            }
        }
    }
}