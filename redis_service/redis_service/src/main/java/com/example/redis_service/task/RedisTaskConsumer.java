package com.example.redis_service.task;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class RedisTaskConsumer {

    private final StringRedisTemplate redisTemplate;

    // Injected automatically by Spring Boot
    public RedisTaskConsumer(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @RabbitListener(queues = "redis-queue")
    public void updateRedis(String message) {
        String[] parts = message.split(":", 2);
        if (parts.length < 2)
            return;

        String key = parts[0].trim();
        String value = parts[1].trim();

        // Use Spring Boot auto-configured Redis template
        redisTemplate.opsForValue().set(key, value);
        System.out.println("Updated Redis: " + key + " -> " + value);
    }
}