package com.example.gestion.repository;

import com.example.gestion.model.Alerte;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlerteRepository extends MongoRepository<Alerte, String> {}
