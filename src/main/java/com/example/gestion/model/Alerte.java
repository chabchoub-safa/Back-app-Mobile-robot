package com.example.gestion.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Document(collection = "alertes")
public class Alerte {
    @Id
    private String id;
    private String type;
    private String valeur;
    private String robotId;
    private LocalDateTime timestamp;
}
