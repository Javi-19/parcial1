package com.example.spring.repositories;

import com.example.spring.model.Measurement;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MeasurementRepository {
    private List<Measurement> measurements;

    public void save(Measurement measurement) {
        measurements.add(measurement);
    }

    public List<Measurement> findAll() {
        return measurements;
    }
    public Measurement findById(int id){
        return measurements.stream().filter(m->m.getId()==id).findFirst().get();
    }
}
