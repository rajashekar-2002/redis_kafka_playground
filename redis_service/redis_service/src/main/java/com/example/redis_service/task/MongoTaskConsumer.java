package com.example.redis_service.task;

import com.example.redis_service.mdoels.KeyValueDocument;
import com.example.redis_service.repository.KeyValueRepository;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class MongoTaskConsumer {

    private final KeyValueRepository repository;

    public MongoTaskConsumer(KeyValueRepository repository) {
        this.repository = repository;
    }

    @RabbitListener(queues = "mongo-queue")
    public void updateMongo(String message) {
        // Parse key:value
        String[] parts = message.split(":", 2);
        if (parts.length < 2)
            return;

        String key = parts[0];
        String value = parts[1];

        // Create MongoDB document
        KeyValueDocument doc = new KeyValueDocument(key, value);
        repository.save(doc);

        System.out.println("Updated MongoDB: ===================== " + key + " -> " + value);
    }
}