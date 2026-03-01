package com.example.frontend.controller;

import com.example.frontend.dto.KeyValueMessage;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.messaging.handler.annotation.MessageMapping;

@Controller
public class KeyValueController {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @Autowired
    private SimpMessagingTemplate simpMessagingTemplate; // for WebSocket broadcasting

    @Autowired
    private ObjectMapper objectMapper; // ✅ Autowired ObjectMapper

    private static final String TOPIC = "kv-topic";

    // ------------------------
    // WebSocket endpoint: broadcast to all clients and send to Kafka
    // ------------------------
    @MessageMapping("/add")
    public void handleKeyValue(KeyValueMessage msg) {
        try {
            // Serialize to JSON
            String jsonMessage = objectMapper.writeValueAsString(msg);

            // Send to Kafka
            kafkaTemplate.send(TOPIC, jsonMessage);

            // Broadcast ACK
            simpMessagingTemplate.convertAndSend("/topic/kv-updates",
                    "Frontend received: " + jsonMessage);

            System.out.println("Frontend received: " + jsonMessage);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ------------------------
    // Fetch all keys from RedisService
    // ------------------------
    @MessageMapping("/fetchAll") // frontend sends to /app/fetchAll
    public void fetchAllKeys() {
        kafkaTemplate.send(TOPIC, "FETCH_ALL_KEYS");
        System.out.println("Sent FETCH_ALL_KEYS request to RedisService");
    }

}