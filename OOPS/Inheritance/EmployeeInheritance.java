package inheritance;


class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    void displayDetails() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

class Manager extends Employee {
    String department;

    Manager(int id, String name, double salary,
            String department) {

        super(id, name, salary);
        this.department = department;
    }

    void displayManager() {
        displayDetails();
        System.out.println("Department: " + department);
    }
}

public class EmployeeInheritance {
    public static void main(String[] args) {

        Manager manager = new Manager(
            101, "Rahul", 50000, "IT"
        );

        manager.displayManager();
    }
}

