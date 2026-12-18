// You can pass the current object to another method using this.
class Human {

    int id = 101;

    void display(Human s) {
        System.out.println("Human ID: " + s.id);
    }

    void show() {
        display(this);
    }

    public static void main(String[] args) {

        Human s1 = new Human();

        s1.show();
    }
}