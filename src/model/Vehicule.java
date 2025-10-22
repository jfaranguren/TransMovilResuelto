package model;

import java.text.SimpleDateFormat;
import java.util.Date;

public abstract class Vehicule { // Se crearan o no objetos Vehiculo?

    private String id;
    private Brand brand;
    private String model;
    private int fabricationYear;
    private double maxSpeed;
    private double currentSpeed;
    private double maxFuelCapacity;
    private double currentFuelPercentage;

    public Vehicule(Brand brand, String model, int fabricationYear, double maxSpeed, double maxFuelCapacity) {

        id = new SimpleDateFormat("MMddHHmmss.SSS").format(new Date());
        this.brand = brand;
        this.model = model;
        this.fabricationYear = fabricationYear;
        this.maxSpeed = maxSpeed;
        this.maxFuelCapacity = maxFuelCapacity;
        currentSpeed = 0;
        currentFuelPercentage = 0;

    }

    public String getId() {
        return id;
    }

    public Brand getBrand() {
        return brand;
    }

    public void setBrand(Brand brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getFabricationYear() {
        return fabricationYear;
    }

    public void setFabricationYear(int fabricationYear) {
        this.fabricationYear = fabricationYear;
    }

    public double getMaxSpeed() {
        return maxSpeed;
    }

    public void setMaxSpeed(double maxSpeed) {
        this.maxSpeed = maxSpeed;
    }

    public double getCurrentSpeed() {
        return currentSpeed;
    }

    public void setCurrentSpeed(double currentSpeed) {
        this.currentSpeed = currentSpeed;
    }

    public double getMaxFuelCapacity() {
        return maxFuelCapacity;
    }

    public void setMaxFuelCapacity(double maxCapacity) {
        this.maxFuelCapacity = maxCapacity;
    }

    public double getCurrentFuelPercentage() {
        return currentFuelPercentage;
    }

    public void setCurrentFuelPercentage(double currentFuelPercentage) {
        this.currentFuelPercentage = currentFuelPercentage;
    }

    public double increaseSpeed(double speed) {

        if ((currentSpeed + speed) >= maxSpeed) {
            setCurrentSpeed(maxSpeed);
            return maxSpeed;
        }

        setCurrentSpeed(currentSpeed + speed);
        return getCurrentSpeed();
    }

    public double decreaseSpeed(double speed) {

        if (speed <= 0) {
            setCurrentSpeed(0);
            return 0;
        }

        setCurrentSpeed(currentSpeed - speed);
        return getCurrentSpeed();
    }

    @Override
    public String toString() {
        return "id=" + id + ", brand=" + brand + ", model=" + model + ", fabricationYear=" + fabricationYear
                + ", maxSpeed=" + maxSpeed + ", currentSpeed=" + currentSpeed;
    }

    public String getVehiculeStatus(){
        return "id=" + id + ", brand=" + brand +", currentSpeed="+currentSpeed;
    }

    public abstract double calculateAutonomy();

    // Recuerde definir los atributos necesarios para satisfacer el enunciado

    // Recuerde definir los metodos concretos y abstractos necesarios para
    // satisfacer las funcionalidades

}
