package org.adriano.models;

public class Car extends Vehicle {
    private String category;
    private double engineSize;

    public Car() {
        super();
    }

    public Car(int id, String model, String manufacturer, int mileage, double dailyRate, 
               boolean available, String category, double engineSize) {
        super(id, model, manufacturer, mileage, dailyRate, available);
        this.category = category;
        this.engineSize = engineSize;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getEngineSize() {
        return engineSize;
    }

    public void setEngineSize(double engineSize) {
        this.engineSize = engineSize;
    }

    @Override
    public String getVehicleType() {
        return "CAR";
    }

    @Override
    public String toString() {
        return "Car{" +
                "id=" + getId() +
                ", model='" + getModel() + '\'' +
                ", manufacturer='" + getManufacturer() + '\'' +
                ", category='" + category + '\'' +
                ", engineSize=" + engineSize +
                ", mileage=" + getMileage() +
                ", dailyRate=" + getDailyRate() +
                ", available=" + isAvailable() +
                '}';
    }
}
