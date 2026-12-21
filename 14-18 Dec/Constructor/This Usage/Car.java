// A method can return the current object using this.
class Car {

    int id = 101;

    Car getCar() {
        return this;
    }

    public static void main(String[] args) {

        Car c1 = new Car();

        Car c2 = c1.getCar();

        System.out.println(c2.id);
        System.out.println(c1 == c2);
    }
}