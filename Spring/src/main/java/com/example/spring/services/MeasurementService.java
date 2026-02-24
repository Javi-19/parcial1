package com.example.spring.services;

import com.example.spring.model.Measurement;
import com.example.spring.repositories.DeviceRepository;
import com.example.spring.repositories.MeasurementRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MeasurementService {
    @Autowired
    private DeviceRepository repository;
    @Autowired
    private MeasurementRepository measurementRepository;

    @PostConstruct
    public void init(){

    }

    public DeviceRepository getRepository() {
        return repository;
    }

    public void setRepository(DeviceRepository repository) {
        this.repository = repository;
    }

    public MeasurementRepository getMeasurementRepository() {
        return measurementRepository;
    }

    public void setMeasurementRepository(MeasurementRepository measurementRepository) {
        this.measurementRepository = measurementRepository;
    }


    public void addMeasurement(int id, Long timestamp, double value, int deviceId){
        Measurement measurement = new Measurement();
        measurement.setId(id);
        measurement.setTimestamp(timestamp);
        measurement.setValue(value);
        measurement.setDeviceId(deviceId);
        measurementRepository.save(measurement);
    }

    public List<Measurement> getMeasurement(){
        return measurementRepository.findAll();
    }

    public Measurement findById(int id){
        return measurementRepository.findById(id);
    }

}
