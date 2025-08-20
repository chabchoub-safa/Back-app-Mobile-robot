package com.example.gestion.controller;

import com.example.gestion.model.ActionLog;
import com.example.gestion.service.ActionLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/logs") // Le chemin utilisé dans le frontend
public class ActionLogController {

    @Autowired
    private ActionLogService actionLogService;

    // ✅ Endpoint pour récupérer tous les logs
    @GetMapping
    public List<ActionLog> getAllLogs() {
        return actionLogService.getAllLogs();
    }

    // ✅ Endpoint pour ajouter un log
    @PostMapping
    public void saveLog(@RequestBody ActionLog log) {
        actionLogService.logAction(log.getUsername(), log.getAction());
    }
}
