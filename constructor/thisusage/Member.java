// You can use this to call another instance method of the same class.
class Member {

    void displayName() {
        System.out.println("Rahul");
    }

    void display() {
        System.out.println("Member Details:");
        this.displayName();
    }

    public static void main(String[] args) {
        Member m1 = new Member();
        m1.display();
    }
}