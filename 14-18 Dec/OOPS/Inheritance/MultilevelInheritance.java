package Inheritance;


class LivingBeing {
    void breathe() {
        System.out.println("Breathing");
    }
}

class AnimalType extends LivingBeing {
    void eat() {
        System.out.println("Eating");
    }
}

class Cat extends AnimalType {
    void meow() {
        System.out.println("Meowing");
    }
}

public class MultilevelInheritance {
    public static void main(String[] args) {

        Cat cat = new Cat();

        cat.breathe();
        cat.eat();
        cat.meow();
    }
}

