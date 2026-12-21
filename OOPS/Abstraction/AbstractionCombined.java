package abstraction;

interface Payable {
    double calculatePayment();
}

class FullTimeEmployee extends Employee implements Payable {
    double salary;
    FullTimeEmployee(String name, double salary) {
        super(name);
        this.salary = salary;
    }

    @Override
    void work() {
        System.out.println(name + " is working full-time");
    }

    @Override
    public double calculatePayment() {
        return salary;
    }
}

public class AbstractionCombined {
    public static void main(String[] args) {
        FullTimeEmployee employee = new FullTimeEmployee("Rahul", 40000);
        employee.work();
        System.out.println("Employee: " + employee.name);
        System.out.println("Payment: " + employee.calculatePayment());
    }
}
