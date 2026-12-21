class Animal2 {

    Animal2(String name) {
        System.out.println("Animal: " + name);
    }
}

class Dog2 extends Animal2 {

    Dog2() {
        this("Tommy");
        System.out.println("Dog default constructor");
    }

    Dog2(String name) {
        super("Animal");
        System.out.println("Dog name: " + name);
    }
}

public class usingThisSuper {

    public static void main(String[] args) {

        Dog2 d1 = new Dog2();
    }
}