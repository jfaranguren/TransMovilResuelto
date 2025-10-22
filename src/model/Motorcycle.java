package model;

public class Motorcycle extends Vehicule {

    private int motorTimes;

    public Motorcycle(Brand brand, String model, int fabricationYear, double maxSpeed, double maxFuelCapacity,
            int motorTimes) {
        super(brand, model, fabricationYear, maxSpeed, maxFuelCapacity);
        this.motorTimes = motorTimes;
    }

    public int getMotorTimes() {
        return motorTimes;
    }

    public void setMotorTimes(int motorTimes) {
        this.motorTimes = motorTimes;
    }

    @Override
    public double calculateAutonomy() {
        return getMaxFuelCapacity() * motorTimes + 20;
    }

    @Override
    public String toString() {
        return super.toString() + ", maxFuelCapacity=" + getMaxFuelCapacity() + "gallons," + " Autonomy= "
                + calculateAutonomy() + "km";
    }

}
