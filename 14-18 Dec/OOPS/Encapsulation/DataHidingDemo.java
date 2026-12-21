package Encapsulation;
class BankAccount {
    private double balance = 5000;

    public double getBalance() {
        return balance;
    }
}

public class DataHidingDemo {
    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        System.out.println("Balance: " + account.getBalance());

        // Not allowed:
        // account.balance = 10000;
    }
}
