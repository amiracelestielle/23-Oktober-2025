public class Main {
    public static void main(String[] args) {
        Vehicle2 toyota = new Vehicle2("audi", 2023);
        ElectricCar tesla = new ElectricCar("tesla" , 2024 ,"Model S", "Electric" , 100);
        Motorcycle Honda = new Motorcycle("Honda" , 160);

        System.out.print("\n=== Vehicle ===");
        toyota.displayInfo();
        System.out.print("\n=== ElectricCar ===");
        tesla.displayInfo();
        System.out.print("\n=== MotorCycle ===");
        Honda.displayInfo();
        }
    }

