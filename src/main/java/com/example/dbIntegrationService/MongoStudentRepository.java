package com.example.dbIntegrationService;

import org.springframework.data.mongodb.repository.MongoRepository;

// Repository interface for MongoDB Student entity
public interface MongoStudentRepository extends MongoRepository<MongoStudent, Long> {
}
