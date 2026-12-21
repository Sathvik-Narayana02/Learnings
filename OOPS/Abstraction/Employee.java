package abstraction;

abstract class Employee {
    String name;
    Employee(String name) {
        this.name = name;
        System.out.println("Employee constructor called");
    }
    abstract void work();
}
