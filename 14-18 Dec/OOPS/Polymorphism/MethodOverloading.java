package Polymorphism;


class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }

    double add(int a, double b) {
        return a + b;
    }
}

public class MethodOverloading {
    public static void main(String[] args) {

        Calculator calc = new Calculator();

        System.out.println(calc.add(10, 20));
        System.out.println(calc.add(10, 20, 30));
        System.out.println(calc.add(10.5, 20.5));
        System.out.println(calc.add(10, 20.5));
    }
}


// Important observations:
// - All methods have the same name: add().
// - Their parameter lists are different.
// - The compiler determines which method to call based on the arguments.
// - Changing only the return type does not create valid overloading.

