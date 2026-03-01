package com.example.redis_service.repository;

import com.example.redis_service.mdoels.KeyValueDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface KeyValueRepository extends MongoRepository<KeyValueDocument, String> {
    // Spring Data MongoDB handles basic CRUD automatically
}