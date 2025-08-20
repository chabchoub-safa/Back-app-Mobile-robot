package com.example.gestion.repository;

import com.example.gestion.model.ActionLog;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ActionLogRepository extends MongoRepository<ActionLog, String> {
}
