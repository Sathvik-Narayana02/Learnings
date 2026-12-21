package abstraction;

interface PaymentMethod {
    void makePayment();
}

class UPIPayment implements PaymentMethod {
    @Override
    public void makePayment() {
        System.out.println("Payment completed using UPI");
    }
}

public class InterfaceBasicsDemo {
    public static void main(String[] args) {
        UPIPayment payment = new UPIPayment();
        payment.makePayment();
    }
}
