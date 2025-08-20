package com.example.gestion.service;

import com.example.gestion.model.RobotData;
import com.example.gestion.repository.RobotDataRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.util.Date;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

@Service
public class MqttService {
    private final RobotDataRepository repository;
    private final MqttClient client;
    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
    private Instant lastMessageTime = Instant.now();

    public MqttService(RobotDataRepository repo) throws MqttException, MqttException {
        this.repository = repo;
        this.client = new MqttClient("tcp://broker.emqx.io:1883", MqttClient.generateClientId());
        connectAndSubscribe();
        startOfflineCheck();
    }

    private void connectAndSubscribe() throws MqttException {
        client.connect();
        client.subscribe("robot/status", (topic, msg) -> {
            String json = new String(msg.getPayload());
            ObjectMapper mapper = new ObjectMapper();
            RobotData data = mapper.readValue(json, RobotData.class);
            data.setState("on");
            repository.save(data);
            lastMessageTime = Instant.now();
        });
    }

    // 🔁 Vérifie toutes les 30 sec si aucun message reçu
    private void startOfflineCheck() {
        scheduler.scheduleAtFixedRate(() -> {
            if (Duration.between(lastMessageTime, Instant.now()).getSeconds() > 30) {
                repository.findTopByOrderByTimestampDesc().ifPresent(last -> {
                    if (!"off".equals(last.getState())) {
                        last.setState("off");
                        last.setTimestamp(new Date());
                        repository.save(last);
                    }
                });
            }
        }, 30, 30, TimeUnit.SECONDS);
    }

    public RobotData getLastData() {
        return repository.findTopByOrderByTimestampDesc().orElse(null);
    }
}
