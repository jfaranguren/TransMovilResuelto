package model;

public class ElectricMotorcycle extends Motorcycle implements Electricable {

    public ElectricMotorcycle(Brand brand, String model, int fabricationYear, double maxSpeed, double maxFuelCapacity,
            int motorTimes) {
        super(brand, model, fabricationYear, maxSpeed, maxFuelCapacity, motorTimes);

    }

    @Override
    public String toString() {
        return super.toString() + ", maxElectricCapacity=" + getMaxFuelCapacity() + " amperes, " + " Autonomy= "
                + calculateAutonomy() + " km";
    }

    @Override
    public String chargeLevel() {

        return "El nivel de carga actual para esta Moto Electrica es: " + (getCurrentFuelPercentage() * 100) + " %";
    }

    @Override
    public double chargeBattery(double chargeLevel) {

        if ((getCurrentFuelPercentage() + chargeLevel) >= 1) {
            setCurrentFuelPercentage(1);
            return 1;
        }

        setCurrentFuelPercentage(chargeLevel);
        return getCurrentFuelPercentage();

    }

}
