package model;

public class Car extends Vehicule {

    public Car(Brand brand, String model, int fabricationYear, double maxSpeed, double maxFuelCapacity) {
        super(brand, model, fabricationYear, maxSpeed, maxFuelCapacity);
    }

    @Override
    public double calculateAutonomy() {

        return getMaxFuelCapacity() * (getMaxSpeed() / 2) + 20;
    }

    @Override
    public String toString() {
        return super.toString() + ", maxFuelCapacity=" + getMaxFuelCapacity() + "gallons," + " Autonomy= "
                + calculateAutonomy() + "km";
    }

}
