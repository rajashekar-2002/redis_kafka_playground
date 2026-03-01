package com.example.frontend.listener;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class FrontendKafkaListener {

    private final SimpMessagingTemplate simpMessagingTemplate;

    public FrontendKafkaListener(SimpMessagingTemplate simpMessagingTemplate) {
        this.simpMessagingTemplate = simpMessagingTemplate;
    }

    @KafkaListener(topics = "kv-topic", groupId = "frontend-group")
    public void consume(String message) {
        System.out.println("Frontend consumed from Kafka: " + message);

        if (message.startsWith("REDIS:")) {
            // remove prefix
            String data = message.substring(6);
            simpMessagingTemplate.convertAndSend("/topic/kv-updates", data);
        }
    }
}