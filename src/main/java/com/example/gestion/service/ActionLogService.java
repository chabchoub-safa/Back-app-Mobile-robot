package com.example.gestion.service;

import com.example.gestion.model.ActionLog;
import com.example.gestion.repository.ActionLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ActionLogService {

    @Autowired
    private ActionLogRepository repository;

    public void logAction(String username, String action) {
        ActionLog log = new ActionLog();
        log.setUsername(username);
        log.setAction(action);
        log.setTimestamp(LocalDateTime.now());
        repository.save(log);
    }

    public List<ActionLog> getAllLogs() {
        return repository.findAll(Sort.by(Sort.Direction.DESC, "timestamp"));
    }
}
