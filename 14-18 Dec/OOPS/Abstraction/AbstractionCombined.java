package Abstraction;

interface Payable {
    double calculatePayment();
}

abstract class Employee {

    String name;

    Employee(String name) {
        this.name = name;
    }

    void displayName() {
        System.out.println("Employee: " + name);
    }
}

class FullTimeEmployee extends Employee implements Payable {

    double salary;

    FullTimeEmployee(String name, double salary) {
        super(name);
        this.salary = salary;
    }

    public double calculatePayment() {
        return salary;
    }
}

public class AbstractionCombined {
    public static void main(String[] args) {

        FullTimeEmployee employee =
            new FullTimeEmployee("Rahul", 40000);

        employee.displayName();

        System.out.println(
            "Payment: " + employee.calculatePayment()
        );
    }
}