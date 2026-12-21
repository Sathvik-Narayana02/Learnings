package abstraction;

class Developer extends Employee {
    Developer(String name) {
        super(name);
        System.out.println("Developer constructor called");
    }

    @Override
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
