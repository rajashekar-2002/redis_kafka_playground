package com.example.redis_service.listener;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import com.example.redis_service.config.RabbitConfig;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.example.redis_service.dto.KeyValueMessage;

@Service
public class RedisServiceListener {

    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public RedisServiceListener(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @KafkaListener(topics = "kv-topic", groupId = "redis-service-group")
    public void listen(String message) {
        try {
            // Deserialize JSON
            KeyValueMessage kvMsg = objectMapper.readValue(message, KeyValueMessage.class);

            String key = kvMsg.getKey();
            String value = kvMsg.getValue();
            String operation = kvMsg.getOperation();

            System.out.println("Redis service received: operation=" + operation + ", key=" + key + ", value=" + value);

            // Construct message for RabbitMQ (can still send as key:value)
            String rabbitMessage = key + ":" + value;
            rabbitTemplate.convertAndSend(RabbitConfig.REDIS_QUEUE, rabbitMessage);
            rabbitTemplate.convertAndSend(RabbitConfig.MONGO_QUEUE, rabbitMessage);

            System.out.println("Sent to RabbitMQ queues: " + rabbitMessage);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}