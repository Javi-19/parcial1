package com.example.spring.repositories;

import com.example.spring.model.Measurement;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@Component
public class MeasurementRepository {
    private List<Measurement> measurements;

    @PostConstruct
    public void init() {
        measurements = new ArrayList<>();
    }

    public void save(Measurement measurement) {
        measurements.add(measurement);
    }

    public List<Measurement> findAll() {
        return measurements;
    }

    public Measurement findById(int id) {
        return measurements.stream()
                .filter(m -> m.getId() == id)
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Measurement id not found: " + id));
    }
}