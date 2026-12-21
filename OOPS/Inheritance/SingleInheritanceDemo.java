package inheritance;

class Payment {
    void validatePayment() {
        System.out.println("Validating payment details...");
    }

    void generateReceipt() {
        System.out.println("Payment receipt generated.");
    }
}

class UPIPayment extends Payment {
    void makeUPIPayment() {
        System.out.println("Payment completed using UPI.");
    }
}

public class SingleInheritanceDemo {
    public static void main(String[] args) {
        UPIPayment payment = new UPIPayment();
        payment.validatePayment();  // Inherited method
        payment.generateReceipt();  // Inherited method
        payment.makeUPIPayment();   // Child class method
    }
}
