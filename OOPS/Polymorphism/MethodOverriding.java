package Polymorphism;


class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {
    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}

public class MethodOverriding {
    public static void main(String[] args) {

        Animal a1 = new Dog();
        Animal a2 = new Cat();

        a1.sound();
        a2.sound();
    }
}


// - Animal is the reference type.
// - a1 is the reference variable.
// - new Dog() creates a Dog object.
// - The reference type determines which members are accessible at compile time.
// - The actual object type determines which overridden instance method executes at runtime.

