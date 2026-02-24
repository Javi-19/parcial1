package com.example.spring.model;

public class Measurement {
    private int id;
    private Long timestamp;
    private double value;
    private int deviceId;

    public Measurement(int id, Long timestamp, double value, int idDispositivo) {
        this.id = id;
        this.timestamp = timestamp;
        this.value = value;
        this.deviceId = idDispositivo;
    }

    public Measurement() {

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Long timestamp) {
        this.timestamp = timestamp;
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        this.value = value;
    }

    public int getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(int deviceId) {
        this.deviceId = deviceId;
    }
}
