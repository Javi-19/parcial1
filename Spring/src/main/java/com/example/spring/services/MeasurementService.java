package com.example.spring.services;

import com.example.spring.model.Measurement;
import com.example.spring.repositories.MeasurementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MeasurementService {

    @Autowired
    private MeasurementRepository measurementRepository;

    public void addMeasurement(int id, Long timestamp, double value, int deviceId) {
        Measurement measurement = new Measurement();
        measurement.setId(id);
        measurement.setTimestamp(timestamp);
        measurement.setValue(value);
        measurement.setDeviceId(deviceId);
        measurementRepository.save(measurement);
    }

    public List<Measurement> getMeasurement() {
        return measurementRepository.findAll();
    }

    public Measurement findById(int id) {
        return measurementRepository.findById(id);
    }
}