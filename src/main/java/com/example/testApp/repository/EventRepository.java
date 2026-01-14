package com.example.testApp.repository;

import com.example.testApp.entity.EventDoc;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface EventRepository extends MongoRepository<EventDoc, String> {
}
