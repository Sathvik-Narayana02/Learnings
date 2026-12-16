// LSP violation: CashOnDelivery cannot collect payment at checkout.
class LspViolation {
    abstract static class PaymentProcessor {
        // On success, the payment has been collected at checkout.
        abstract void payAtCheckout(int amountInRupees);
    }

    static class CashOnDelivery extends PaymentProcessor {
        @Override
        void payAtCheckout(int amountInRupees) {
            throw new UnsupportedOperationException(
                "Cash can only be collected at delivery."
            );
        }
    }
}

// Corrected design: separate processors for checkout and delivery.
abstract class PaymentProcessor {
    abstract void payAtCheckout(int amountInRupees);
}

class CardPayment extends PaymentProcessor {
    @Override
    void payAtCheckout(int amountInRupees) {
        System.out.println("Collected Rs. " + amountInRupees + " by card.");
    }
}

class UPIPayment extends PaymentProcessor {
    @Override
    void payAtCheckout(int amountInRupees) {
        System.out.println("Collected Rs. " + amountInRupees + " via UPI.");
    }
}

class WalletPayment extends PaymentProcessor {
    @Override
    void payAtCheckout(int amountInRupees) {
        System.out.println("Collected Rs. " + amountInRupees + " from wallet.");
    }
}

abstract class CashProcessor {
    abstract void collectOnDelivery(int amountInRupees);
}

class CashOnDelivery extends CashProcessor {
    @Override
    void collectOnDelivery(int amountInRupees) {
        System.out.println("Collected Rs. " + amountInRupees + " at delivery.");
    }
}

public class LSP {
    static void checkout(PaymentProcessor processor, int amountInRupees) {
        processor.payAtCheckout(amountInRupees);
    }

    public static void main(String[] args) {
        checkout(new CardPayment(), 500);
        checkout(new UPIPayment(), 250);
        checkout(new WalletPayment(), 100);

        CashOnDelivery cash = new CashOnDelivery();
        cash.collectOnDelivery(750);

        // checkout(cash, 750); // Compile-time error, not a runtime exception.
    }
}