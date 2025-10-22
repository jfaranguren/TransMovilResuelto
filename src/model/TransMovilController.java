package model;

import java.util.ArrayList;

public class TransMovilController {

    private ArrayList<Vehicule> vehicules;

    public TransMovilController() {

        vehicules = new ArrayList<Vehicule>();
        loadTestVehicules();

    }

    /**
     * Descripcion: Permite cargar algunos vehiculos en el sistema apenas se ejecuta
     * el programa
     * pre: El ArrayList de Vehiculo debe estar inicializado
     * pos: El ArrayList de Vehiculo queda con al menos un elemento de cada subtipo
     * de Vehiculo registrado
     */
    public void loadTestVehicules() {

        // Agregar aca un objeto de cada subtipo de Vehiculo para poder hacer pruebas de
        // las funcionalidades
        registerVehicule(4, "Picanto", 2020, 100, 8, 1); // Carro Combustible
        registerVehicule(1, "AvEo", 2025, 150, 10, 2); // Carro Electrico
        registerVehicule(3, "Eagle", 2024, 90, 4, 4, 1); // Moto Combustible
        registerVehicule(2, "HawkE", 2025, 100, 5, 4, 2); // Moto Electrica
        registerVehicle(1, "Bastion", 2023, 80, 15, 1000); // Camion

    }

    public boolean registerVehicule(int brand, String model, int fabricationYear, double maxSpeed,
            double maxFuelCapacity, int type) {

        if (type == 2) {
            return vehicules
                    .add(new ElectricCar(calculateBrand(brand), model, fabricationYear, maxSpeed, maxFuelCapacity));
        }

        return vehicules.add(new Car(calculateBrand(brand), model, fabricationYear, maxSpeed, maxFuelCapacity));
    }

    public boolean registerVehicule(int brand, String model, int fabricationYear, double maxSpeed,
            double maxFuelCapacity, int motorTimes, int type) {

        if (type == 2) {
            return vehicules.add(new ElectricMotorcycle(calculateBrand(brand), model, fabricationYear, maxSpeed,
                    maxFuelCapacity, motorTimes));
        }
        return vehicules.add(
                new Motorcycle(calculateBrand(brand), model, fabricationYear, maxSpeed, maxFuelCapacity, motorTimes));
    }

    public boolean registerVehicle(int brand, String model, int fabricationYear, double maxSpeed,
            double maxFuelCapacity, double maxWeigthLoad) {

        return vehicules.add(
                new Truck(calculateBrand(brand), model, fabricationYear, maxSpeed, maxFuelCapacity, maxWeigthLoad));

    }

    public Vehicule searchVehicule(String id) {

        for (Vehicule vehicule : vehicules) {

            if (vehicule.getId().equals(id)) {
                return vehicule;
            }
        }

        return null;

    }

    public String showVehicule(String id) {

        String msg = searchVehicule(id).toString();

        if (msg == null) {
            return "Error, vehiculo no encontrado";
        }

        return msg;

    }

    public String increaseSpeed(String id, double speed) {

        Vehicule myVehicule = searchVehicule(id);

        String initialSpeedMessage = "Velocidad inicial:" +myVehicule.getVehiculeStatus();

        myVehicule.increaseSpeed(speed);

        String finalSpeedMessage = "Velocidad final:" +myVehicule.getVehiculeStatus();

        return initialSpeedMessage+"\n"+finalSpeedMessage;

    }

    public String decreaseSpeed(String id, double speed) {

        Vehicule myVehicule = searchVehicule(id);

        String initialSpeedMessage = "Velocidad inicial:" +myVehicule.getVehiculeStatus();

        myVehicule.decreaseSpeed(speed);

        String finalSpeedMessage = "Velocidad final:" +myVehicule.getVehiculeStatus();

        return initialSpeedMessage+"\n"+finalSpeedMessage;

    }

    public String chargeBattery(String id, double batteryLevel) {

        Vehicule myVehicule = searchVehicule(id);

        if (myVehicule != null && myVehicule instanceof Electricable) {

            ((Electricable) myVehicule).chargeBattery(batteryLevel);

            return ((Electricable) myVehicule).chargeLevel();

        }

        return null;
    }

    public String showMotorcycleAndCarCount() {

        int count = 0;

        for (Vehicule vehicule : vehicules) {
            if (vehicule instanceof Car || vehicule instanceof Motorcycle) {
                count++;
            }
        }

        return "Hay " + count + " motos y carros registrados en el sistema";

    }

    public String showElectricVehiculesCount() {

        int count = 0;

        for (Vehicule vehicule : vehicules) {
            if (vehicule instanceof Electricable) {
                count++;
            }
        }

        return "Hay " + count + " vehiculos electricos registrados en el sistema";

    }

    public String showVehiculesByAutonomy(double autonomy) {

        int count = 0;

        for (Vehicule vehicule : vehicules) {
            if (vehicule.calculateAutonomy() > autonomy) {
                count++;
            }
        }

        return "Hay " + count + " vehiculos con mas autonomia que la proporcionada (" + autonomy
                + ") registrados en el sistema";

    }

    public String vehiculeList() {

        String list = "";

        for (int i = 0; i < vehicules.size(); i++) {

            list += (i + 1) + ". " + vehicules.get(i).getId() + "-" + vehicules.get(i).getModel() + "\n";
        }

        return list;
    }

    /**
     * Descripcion: Genera el listado de marcas registradas en el sistema
     * 
     * @return String, el listado de marcas registradas
     */
    public String brandList() {

        String list = "";

        for (int i = 0; i < Brand.values().length; i++) {

            list += (i + 1) + ". " + Brand.values()[i] + "\n";
        }

        return list;

    }

    /**
     * Descripcion: Calcula la marca de vehiculo a partir de la seleccion del
     * usuario
     * 
     * @param option int, codigo de marca seleccionado por el usuario
     * @return Brand, la marca calculada
     */
    public Brand calculateBrand(int option) {

        Brand myBrand = null;

        if ((option - 1) >= 0 && (option - 1) < Brand.values().length) {

            myBrand = Brand.values()[option - 1];
        }

        return myBrand;
    }

    /**
     * Descripcion: Calcula la cantidad de marcas de vehiculo registradas en el
     * sistema
     *
     * @return int, la cantidad de marcas registradas
     */
    public int calculateNumberOfBrands() {

        return Brand.values().length;
    }

}