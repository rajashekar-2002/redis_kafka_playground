package com.example.frontend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// Simple POJO to hold key-value input
@Data
@AllArgsConstructor
@NoArgsConstructor
public class KeyValueMessage {
    private String key;
    private String value;
}