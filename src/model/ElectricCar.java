package model;

public class ElectricCar extends Car implements Electricable {

    public ElectricCar(Brand brand, String model, int fabricationYear, double maxSpeed, double maxCellCapacity) {
        super(brand, model, fabricationYear, maxSpeed, maxCellCapacity);
    }

    @Override
    public String toString() {
        return super.toString() + ", maxElectricCapacity=" + getMaxFuelCapacity() + " amperes, " + " Autonomy= "
                + calculateAutonomy() + " km";
    }

    @Override
    public String chargeLevel() {

        return "El nivel de carga actual para este Carro Electrico es: " + (getCurrentFuelPercentage() * 100) + " %";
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
