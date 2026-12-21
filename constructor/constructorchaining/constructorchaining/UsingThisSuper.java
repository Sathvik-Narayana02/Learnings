
package constructorchaining;

class Vehicle {
    String brand;
    String registrationNumber;

    Vehicle(String brand, String registrationNumber) {
        this.brand = brand;
        this.registrationNumber = registrationNumber;
        System.out.println("Vehicle constructor");
    }
}

class Car extends Vehicle {
    int seatingCapacity;
    String fuelType;

    // Default constructor
    Car() {
        this("Toyota", "TS09AB1234", 5, "Petrol");
        System.out.println("Default Car constructor");
    }

    // Parameterized constructor
    Car(String brand, String registrationNumber,
        int seatingCapacity, String fuelType) {
        super(brand, registrationNumber);
        this.seatingCapacity = seatingCapacity;
        this.fuelType = fuelType;
        System.out.println("Parameterized Car constructor");
    }

    void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Registration: " + registrationNumber);
        System.out.println("Seating Capacity: " + seatingCapacity);
        System.out.println("Fuel Type: " + fuelType);
    }
}

public class UsingThisSuper {
    public static void main(String[] args) {
        Car car1 = new Car();
        System.out.println("Car Details:");
        car1.displayDetails();
    }
}
