package com.example.redis_service.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    // Queue name for Redis updates
    public static final String REDIS_QUEUE = "redis-queue";

    // Queue name for MongoDB updates
    public static final String MONGO_QUEUE = "mongo-queue";

    @Bean
    public Queue redisQueue() {
        // Durable queue that survives broker restarts
        return new Queue(REDIS_QUEUE, true);
    }

    @Bean
    public Queue mongoQueue() {
        // Durable queue that survives broker restarts
        return new Queue(MONGO_QUEUE, true);
    }
}