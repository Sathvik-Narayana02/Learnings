package Abstraction;

abstract class Shape {

    abstract double calculateArea();

    void display() {
        System.out.println("Calculating shape area");
    }
}

class Circle extends Shape {

    double radius = 5;

    double calculateArea() {
        return 3.14 * radius * radius;
    }
}

class Rectangle extends Shape {

    double length = 10;
    double width = 5;

    double calculateArea() {
        return length * width;
    }
}

public class AbstractClass {
    public static void main(String[] args) {

        Circle circle = new Circle();
        circle.display();
        System.out.println("Circle area: " + circle.calculateArea());

        Rectangle rectangle = new Rectangle();
        rectangle.display();
        System.out.println("Rectangle area: " + rectangle.calculateArea());
    }
}
