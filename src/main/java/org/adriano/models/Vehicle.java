package org.adriano.models;

import java.io.Serializable;

public abstract class Vehicle implements Serializable {
    private int id;
    private String model;
    private String manufacturer;
    private int mileage;
    private double dailyRate;
    private boolean available;

    public Vehicle() {
    }

    public Vehicle(int id, String model, String manufacturer, int mileage, double dailyRate, boolean available) {
        this.id = id;
        this.model = model;
        this.manufacturer = manufacturer;
        this.mileage = mileage;
        this.dailyRate = dailyRate;
        this.available = available;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public int getMileage() {
        return mileage;
    }

    public void setMileage(int mileage) {
        this.mileage = mileage;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public void setDailyRate(double dailyRate) {
        this.dailyRate = dailyRate;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public abstract String getVehicleType();
}
