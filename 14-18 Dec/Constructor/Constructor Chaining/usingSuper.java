class Animal{
    Animal() {
        System.out.println("Animal Default constructor");
    }
}

class Dog extends Animal{
    Dog() {
        super();
        System.out.println("Dog Constructor");
    }
}

public class usingSuper {
    public static void main(String[] args) {
        Dog d1 = new Dog();
    }
}
