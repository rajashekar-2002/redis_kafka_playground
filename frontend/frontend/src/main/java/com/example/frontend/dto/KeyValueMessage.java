package com.example.frontend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// Simple POJO to hold key-value input
@Data
@AllArgsConstructor
@NoArgsConstructor
public class KeyValueMessage {
    private String operation; // e.g., "SET", "GET", "DEL"
    private String key;
    private String value; // optional for GET/DEL
}