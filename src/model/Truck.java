package model;

public class Truck extends Vehicule {

    private double maxWeigthLoad;

    public Truck(Brand brand, String model, int fabricationYear, double maxSpeed, double maxFuelCapacity,
            double maxWeigthLoad) {
        super(brand, model, fabricationYear, maxSpeed, maxFuelCapacity);
        this.maxWeigthLoad = maxWeigthLoad;
    }

    public double getMaxWeigthLoad() {
        return maxWeigthLoad;
    }

    public void setMaxWeigthLoad(double maxWeigthLoad) {
        this.maxWeigthLoad = maxWeigthLoad;
    }

    @Override
    public double calculateAutonomy() {
        return getMaxFuelCapacity() * 1000 - maxWeigthLoad / 100;
    }

    @Override
    public String toString() {
        return super.toString() + ", maxFuelCapacity=" + getMaxFuelCapacity() + "gallons," + "maxWeigthLoad="
                + maxWeigthLoad + "kg," + " Autonomy= " + calculateAutonomy() + "km";
    }

}
