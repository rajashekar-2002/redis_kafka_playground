package com.example.redis_service.task;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.example.redis_service.dto.KeyValueMessage;

@Service
public class RedisTaskConsumer {

    private final StringRedisTemplate redisTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public RedisTaskConsumer(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @RabbitListener(queues = "redis-queue")
    public void updateRedis(String message) {
        try {
            // Deserialize JSON
            KeyValueMessage kv = objectMapper.readValue(message, KeyValueMessage.class);

            String key = kv.getKey();
            String value = kv.getValue();
            String operation = kv.getOperation();

            switch (operation.toUpperCase()) {
                case "SET":
                    redisTemplate.opsForValue().set(key, value);
                    System.out.println("SET " + key + " -> " + value);
                    break;
                case "DEL":
                    redisTemplate.delete(key);
                    System.out.println("DEL " + key);
                    break;
                case "GET":
                    String val = redisTemplate.opsForValue().get(key);
                    System.out.println("GET " + key + " = " + val);
                    break;
                default:
                    System.out.println("Unknown operation: " + operation);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}