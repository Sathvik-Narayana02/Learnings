package inheritance;

class User {
    int userId;
    String userName;

    void displayUserDetails() {
        System.out.println("User ID: " + userId);
        System.out.println("User Name: " + userName);
    }
}

class Customer extends User {
    String deliveryAddress;

    void placeOrder() {
        System.out.println("Order placed successfully!");
        System.out.println("Delivery Address: " + deliveryAddress);
    }
}

class PremiumCustomer extends Customer {
    double discountPercentage;

    void applyDiscount(double orderAmount) {
        double discount = orderAmount * discountPercentage / 100;
        double finalAmount = orderAmount - discount;
        System.out.println("Original Amount: " + orderAmount);
        System.out.println("Discount: " + discount);
        System.out.println("Final Amount: " + finalAmount);
    }
}

public class MultilevelInheritance {

    public static void main(String[] args) {
        PremiumCustomer customer = new PremiumCustomer();

        // User details
        customer.userId = 101;
        customer.userName = "Sathvik";

        // Customer details
        customer.deliveryAddress = "Hyderabad";

        // Premium customer details
        customer.discountPercentage = 10;

        customer.displayUserDetails();
        customer.placeOrder();
        customer.applyDiscount(1000);
    }
}
