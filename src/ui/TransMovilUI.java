package ui;

import java.util.Scanner;

import model.TransMovilController;

public class TransMovilUI {

    private Scanner input;
    private TransMovilController control;

    public TransMovilUI() {
        input = new Scanner(System.in);
        control = new TransMovilController();
    }

    public static void main(String[] args) {
        TransMovilUI ui = new TransMovilUI();
        ui.menu();
    }

    /**
     * Descripcion: Presenta el menu principal de opciones al usuario
     */
    public void menu() {

        System.out.println("Bienvenido a TransMovil");
        int option;
        do {

            System.out.println("=== TransMovil - Menu Principal ===");
            System.out.println("Seleccione una opcion:");
            System.out.println("1. Registrar cada tipo de vehiculo en la flota.");
            System.out.println("2. Consultar la informacion de un vehiculo registrado en la flota.");
            System.out.println("3. Simular la aceleración o frenado de un vehiculo.");
            System.out.println("4. Cargar batería de un vehiculo electrico.");
            System.out.println("5. Consultar el numero de motocicletas y automoviles registrados.");
            System.out.println("6. Consultar el numero de vehiculos electricos registrados.");
            System.out.println("7. Consultar el numero de vehiculos dado un valor de autonomia.");
            System.out.println("0. Salir.");
            option = input.nextInt();
            switch (option) {
                case 1:
                    registerVehicles();
                    break;
                case 2:
                    consultVehicle();
                    break;
                case 3:
                    simulateAccelerateBrake();
                    break;
                case 4:
                    chargeElectricVehicle();
                    break;
                case 5:
                    showMotorcyclesAndAutomobilesCount();
                    break;
                case 6:
                    showElectricVehiclesCount();
                    break;
                case 7:
                    showVehicleCountByAutonomy();
                    break;
                case 0:
                    System.out.println("Gracias por usar nuestros servicios.");
                    break;
                default:
                    System.out.println("Opción no válida.");
                    break;
            }
            System.out.println();
        } while (option != 0);
    }

    /**
     * Descripcion: Permite registrar vehiculos en el sistema
     */
    public void registerVehicles() {

        System.out.println("\nRegistro de Vehiculos:");
        int vehiculeOption;
        do {

            System.out.println("\nSeleccione el tipo de vehiculo:");
            System.out.println("1 - Automovil");
            System.out.println("2 - Motocicleta");
            System.out.println("3 - Camion");
            System.out.print("Seleccione el tipo (1-3): ");
            vehiculeOption = input.nextInt();

            if (vehiculeOption < 1 || vehiculeOption > 3) {
                System.out.println("\nDigite una opcion valida.");
            }

        } while (vehiculeOption < 1 || vehiculeOption > 3);

        int vehiculeTypeOption = 1;
        if (vehiculeOption < 3) {

            do {

                System.out.println("\n¿El vehiculo es de Combustible o Electrico");
                System.out.println("1 - Combustible");
                System.out.println("2 - Electrico");
                System.out.print("Seleccione el tipo (1-2): ");
                vehiculeTypeOption = input.nextInt();

                if (vehiculeTypeOption < 1 || vehiculeTypeOption > 2) {
                    System.out.println("\nDigite una opcion valida.");
                }

            } while (vehiculeTypeOption < 1 || vehiculeTypeOption > 2);
        }

        int brand;
        int brandNumber = control.calculateNumberOfBrands();

        do {
            System.out.println("\nMarcas registradas en el sistema:\n");
            System.out.println(control.brandList());
            System.out.print("Seleccione la marca: ");
            brand = input.nextInt();

            if (brand < 1 || brand > brandNumber) {
                System.out.println("\nDigite una opcion valida.");
            }

        } while (brand < 1 || brand > brandNumber);

        input.nextLine();

        System.out.println("Digite el modelo");
        String model = input.nextLine();

        System.out.println("Digite el anio de fabricacion");
        int fabricationYear = input.nextInt();

        System.out.println("Digite la velocidad maxima");
        double maxSpeed = input.nextDouble();

        System.out.println("Digite la capacidad de combustible maxima");
        double maxFuelCapacity = input.nextDouble();

        boolean result = false;
        switch (vehiculeOption) {
            case 1:
                // Se pide lo especifico para el automovil
                result = control.registerVehicule(brand, model, fabricationYear, maxSpeed, maxFuelCapacity,
                        vehiculeTypeOption);
                break;
            case 2:
                // Se pide lo especifico para la motocicleta
                System.out.println("Digite el numero de tiempos del motor 2 o 4");
                int motorTimes = input.nextInt();

                result = control.registerVehicule(brand, model, fabricationYear, maxSpeed, maxFuelCapacity,
                        motorTimes, vehiculeTypeOption);

                break;
            case 3:
                // Se pide lo especifico para el camion
                System.out.println("Digite el peso maximo que soporta el vehiculo");
                double maxWeigthLoad = input.nextDouble();
                result = control.registerVehicle(brand, model, fabricationYear, maxSpeed, maxFuelCapacity,
                        maxWeigthLoad);
                break;
            default:
                System.out.println("Selección inválida.");
                break;
        }

        if (result) {
            System.out.println("Vehiculo registrado exitosamente");
        } else {
            System.out.println("Error en el registro del vehiculo");
        }

    }

    /**
     * Descripcion: Permite consultar la informacion de un vehiculo
     */
    public void consultVehicle() {

        System.out.println("Estos son los vehiculos registrados");
        System.out.println(control.vehiculeList());

        input.nextLine();
        System.out.println("Digite el codigo del vehiculo a consultar");
        String id = input.nextLine();

        System.out.println(control.showVehicule(id));

    }

    /**
     * Descripcion: Permite simular la aceleracion o freno de un vehiculo
     */
    public void simulateAccelerateBrake() {

        System.out.println("Estos son los vehiculos registrados");
        System.out.println(control.vehiculeList());

        input.nextLine();
        System.out.println("Digite el codigo del vehiculo a simular");
        String id = input.nextLine();

        System.out.println("Digite 1 para Acelerar, 2 para Frenar");
        int option = input.nextInt();

        System.out.println("Digite la velocidad a ajustar");
        double speed = input.nextDouble();

        if (option == 1) {
            System.out.println(control.increaseSpeed(id, speed));
        } else {
            System.out.println(control.decreaseSpeed(id, speed));
        }

    }

    /**
     * Descripcion: Permite cargar un vehiculo electrico
     */
    public void chargeElectricVehicle() {

        System.out.println("Estos son los vehiculos registrados");
        System.out.println(control.vehiculeList());

        input.nextLine();
        System.out.println("Digite el codigo del vehiculo a cargar");
        String id = input.nextLine();

        System.out.println("Digite el nivel de carga deseado (Por ejemplo si es 40% digite 40)");
        double charge = input.nextDouble();

        String result = control.chargeBattery(id, charge / 100);

        if (result == null) {
            System.out.println("Error el vehiculo seleccionado no es electrico");
        } else {
            System.out.println(result);
        }

    }

    /**
     * Descripcion: Permite consultar el numero de motocicletas y automobiles
     * registrados en el sistema
     */
    public void showMotorcyclesAndAutomobilesCount() {

        System.out.println(control.showMotorcycleAndCarCount());

    }

    /**
     * Descripcion: Permite consultar el numero de vehiculos electricos registrados
     * en el sistema
     */
    public void showElectricVehiclesCount() {

        System.out.println(control.showElectricVehiculesCount());

    }

    /**
     * Descripcion: Permite consultar los vehiculos registrados en el sistema que
     * cuentan
     * con un valor mayor o igual de autonomia
     */
    public void showVehicleCountByAutonomy() {

        System.out.println("Digite la autonomia a consultar");
        double autonomy = input.nextDouble();

        System.out.println(control.showVehiculesByAutonomy(autonomy));

    }

}