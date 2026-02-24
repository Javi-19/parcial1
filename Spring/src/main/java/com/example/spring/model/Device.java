package com.example.spring.model;

import java.util.List;

public class Device {
    private int id;
    private String name;
    private String serialNumber;
    private String tyoe;
    private double maxValue;
    private double minValue;
    private Long samplingPeriod;
    private Long timeTolerance;
    private String unit;
    private List<Measurement> measures;

    public Device(int id, String name, String serialNumber, String tyoe, double maxValue, double minValue, Long samplingPeriod, Long timeTolerance, String unit, List<Measurement> measures) {
        this.id = id;
        this.name = name;
        this.serialNumber = serialNumber;
        this.tyoe = tyoe;
        this.maxValue = maxValue;
        this.minValue = minValue;
        this.samplingPeriod = samplingPeriod;
        this.timeTolerance = timeTolerance;
        this.unit = unit;
        this.measures = measures;
    }

    public List<Measurement> getMeasures() {
        return measures;
    }

    public void setMeasures(List<Measurement> measures) {
        this.measures = measures;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getTyoe() {
        return tyoe;
    }

    public void setTyoe(String tyoe) {
        this.tyoe = tyoe;
    }

    public double getMaxValue() {
        return maxValue;
    }

    public void setMaxValue(double maxValue) {
        this.maxValue = maxValue;
    }

    public double getMinValue() {
        return minValue;
    }

    public void setMinValue(double minValue) {
        this.minValue = minValue;
    }

    public Long getSamplingPeriod() {
        return samplingPeriod;
    }

    public void setSamplingPeriod(Long samplingPeriod) {
        this.samplingPeriod = samplingPeriod;
    }

    public Long getTimeTolerance() {
        return timeTolerance;
    }

    public void setTimeTolerance(Long timeTolerance) {
        this.timeTolerance = timeTolerance;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }
}
