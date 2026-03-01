package com.example.frontend.controller;

import com.example.frontend.dto.KeyValueMessage;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class KeyValueController {

    // This method handles messages sent to /app/add
    @MessageMapping("/add")
    @SendTo("/topic/ack") // Sends message to all clients subscribed to /topic/ack
    public String addKeyValue(KeyValueMessage message) {
        // Print to backend console
        System.out.println("Received Key: " + message.getKey() + ", Value: " + message.getValue());

        // Return acknowledgement string to frontend
        return "Key-Value pair added: " + message.getKey() + " -> " + message.getValue();
    }
}
