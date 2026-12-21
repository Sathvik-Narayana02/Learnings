package Abstraction;

interface Payment {
    void pay(double amount);
}

class UpiPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Paid $" + amount + " using UPI");
    }
}

class CardPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Paid $" + amount + " using Card");
    }
}

public class MultipleImplementations {
    public static void main(String[] args) {
        UpiPayment upi = new UpiPayment();
        CardPayment card = new CardPayment();

        upi.pay(500);
        card.pay(1000);
    }
}

