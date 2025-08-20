package com.example.gestion.controller;

import com.example.gestion.model.Alerte;
import com.example.gestion.service.AlerteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alertes")

public class AlerteController {
    @Autowired
    private AlerteService service;

    @PostMapping
    public ResponseEntity<Alerte> recevoir(@RequestBody Alerte alerte) {
        Alerte saved = service.save(alerte);
        return ResponseEntity.ok(saved);
    }

    @GetMapping
    public List<Alerte> getAllAlertes() {
        return service.findAllSortedByTimestampDesc();
    }

}
