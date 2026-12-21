package abstraction;

interface Vehicle {
    void start();
}

interface ElectricVehicle extends Vehicle {
    void charge();
}

class ElectricCar implements ElectricVehicle {

    public void start() {
        System.out.println("Electric car started");
    }

    public void charge() {
        System.out.println("Electric car charging");
    }
}

public class InterfaceInheritance {
    public static void main(String[] args) {

        ElectricCar car = new ElectricCar();

        car.start();
        car.charge();
    }
}
