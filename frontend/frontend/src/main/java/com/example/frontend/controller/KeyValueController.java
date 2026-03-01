package com.example.frontend.controller;

import com.example.frontend.dto.KeyValueMessage;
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

    private static final String TOPIC = "kv-topic";

    // ------------------------
    // WebSocket endpoint: broadcast to all clients and send to Kafka
    // ------------------------
    @MessageMapping("/add") // frontend sends to /app/add
    public void handleKeyValue(KeyValueMessage msg) {
        String kvString = msg.getKey() + ":" + msg.getValue();

        // 1️⃣ Broadcast to all WebSocket clients
        simpMessagingTemplate.convertAndSend("/topic/kv-updates",
                "Frontend received: " + kvString);

        // 2️⃣ Send to Kafka for redis_service
        kafkaTemplate.send(TOPIC, kvString);

        // 3️⃣ Print in frontend console
        System.out.println("Frontend received: " + kvString);
    }
}