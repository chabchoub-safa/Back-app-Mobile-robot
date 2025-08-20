package com.example.gestion.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

@Document(collection = "robot_data")
public class RobotData {
    @Id
    private String id;

    private int battery;
    private String network;
    private boolean obstacle_detecte;
    private double temperature;
    private double vitesse;
    private String state;
    private LocalDateTime timestamp;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getBattery() {
        return battery;
    }

    public void setBattery(int battery) {
        this.battery = battery;
    }

    public String getNetwork() {
        return network;
    }

    public void setNetwork(String network) {
        this.network = network;
    }

    public boolean isObstacle_detecte() {
        return obstacle_detecte;
    }

    public void setObstacle_detecte(boolean obstacle_detecte) {
        this.obstacle_detecte = obstacle_detecte;
    }

    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    public double getVitesse() {
        return vitesse;
    }

    public void setVitesse(double vitesse) {
        this.vitesse = vitesse;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }


    public void setTimestamp(Date date) {
        this.timestamp = date.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDateTime();
    }
    
}
