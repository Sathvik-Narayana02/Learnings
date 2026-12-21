package constructorchaining;
class Employee{
    int employeeId;
    String employeeName;
    Employee(int employeeId, String employeeName){
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        System.out.println("Employee Constructor");
    }
}

class Manager extends Employee{
    String department;
    int teamSize;
    Manager(int employeeId, String employeeName, String department, int teamSize){
        super(employeeId, employeeName);
        this.department = department;
        this.teamSize = teamSize;
        System.out.println("Manager Constructor");
    }

    void displayDetails(){
        System.out.println("Employee Id: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Department: " + department);
        System.out.println("Team Size: " + teamSize);
    }
}

public class UsingSuper {
    public static void main(String[] args) {
        Manager m1 = new Manager(1, "Sathvik", "Java", 10);
        m1.displayDetails();
    }
}
