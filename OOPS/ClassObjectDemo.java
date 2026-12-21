class CarDemo {

    String brand;
    String color;

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Color: " + color);
    }

    public static void main(String[] args) {

        CarDemo car1 = new CarDemo();

        car1.brand = "BMW";
        car1.color = "Black";

        car1.display();
    }
}