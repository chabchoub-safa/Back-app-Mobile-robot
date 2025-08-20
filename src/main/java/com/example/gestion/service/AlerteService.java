package com.example.gestion.service;

import com.example.gestion.model.Alerte;
import com.example.gestion.repository.AlerteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.messaging.simp.SimpMessagingTemplate;

import java.util.List;


@Service
public class AlerteService {
    @Autowired
    private AlerteRepository repo;
    @Autowired private SimpMessagingTemplate template;

    public Alerte save(Alerte alerte) {
        Alerte saved = repo.save(alerte);
        // Envoi via WebSocket
        template.convertAndSend("/topic/alertes", saved);
        return saved;
    }
    public List<Alerte> findAllSortedByTimestampDesc() {
        return repo.findAll(Sort.by(Sort.Direction.DESC, "timestamp"));
    }
}
