package Abstraction;

abstract class Employee {

    String name;

    Employee(String name) {
        this.name = name;
        System.out.println("Employee constructor called");
    }

    abstract void work();
}

class Developer extends Employee {

    Developer(String name) {
        super(name);
        System.out.println("Developer constructor called");
    }

    void work() {
        System.out.println(name + " is writing code");
    }
}

public class AbstractClassConstructor {
    public static void main(String[] args) {

        Developer developer = new Developer("Rahul");
        developer.work();
    }
}
