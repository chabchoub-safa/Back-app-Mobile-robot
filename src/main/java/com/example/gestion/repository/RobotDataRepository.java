package com.example.gestion.repository;

import com.example.gestion.model.RobotData;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RobotDataRepository extends MongoRepository<RobotData, String> {
    Optional<RobotData> findTopByOrderByTimestampDesc();
}
