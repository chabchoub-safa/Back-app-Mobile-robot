package com.example.gestion.controller;

import com.example.gestion.model.RobotData;
import com.example.gestion.service.MqttService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/robot")
public class RobotController {
    private final MqttService mqttService;

    public RobotController(MqttService service) {
        this.mqttService = service;
    }

    @GetMapping("/last")
    public ResponseEntity<RobotData> getLastData() {
        RobotData data = mqttService.getLastData();
        return ResponseEntity.ok(data);
    }
}
