package com.example.redis_service.mdoels;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "key_values")
public class KeyValueDocument {

    @Id
    private String key; // Use key from message as document ID
    private String value;

    public KeyValueDocument() {
    }

    public KeyValueDocument(String key, String value) {
        this.key = key;
        this.value = value;
    }

    // Getters and setters
    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}