package com.example.redis_service.listener;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import com.example.redis_service.config.RabbitConfig;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.example.redis_service.dto.KeyValueMessage;
import com.example.redis_service.service.RedisServiceProducer;

@Service
public class RedisServiceListener {

    private final RabbitTemplate rabbitTemplate;
    private final RedisServiceProducer producer; // ✅ Inject producer
    private final ObjectMapper objectMapper = new ObjectMapper();

    public RedisServiceListener(RabbitTemplate rabbitTemplate, RedisServiceProducer producer) {
        this.rabbitTemplate = rabbitTemplate;
        this.producer = producer;
    }

    @KafkaListener(topics = "kv-topic", groupId = "redis-service-group")
    public void listen(String message) {
        try {
            // Check for FETCH_ALL_KEYS special message
            if ("FETCH_ALL_KEYS".equalsIgnoreCase(message.trim())) {
                System.out.println("Received FETCH_ALL_KEYS request from frontend");
                producer.sendAllKeysToFrontend();
                return;
            }

            // Deserialize JSON
            KeyValueMessage kvMsg = objectMapper.readValue(message, KeyValueMessage.class);

            String key = kvMsg.getKey();
            String value = kvMsg.getValue();
            String operation = kvMsg.getOperation();

            System.out.println("Redis service received: operation=" + operation + ", key=" + key + ", value=" + value);

            // Send to RabbitMQ for Redis & Mongo updates
            String rabbitMessage = key + ":" + value;
            rabbitTemplate.convertAndSend(RabbitConfig.REDIS_QUEUE, rabbitMessage);
            rabbitTemplate.convertAndSend(RabbitConfig.MONGO_QUEUE, rabbitMessage);

            System.out.println("Sent to RabbitMQ queues: " + rabbitMessage);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}