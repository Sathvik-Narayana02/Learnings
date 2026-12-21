
package constructorchaining;

class BankAccount {
    int accountNumber;
    String accountHolder;
    double balance;

    // Default constructor
    BankAccount() {
        this(1001, "Unknown", 0.0);
        System.out.println("Default account created");
    }

    // Parameterized constructor
    BankAccount(int accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
        System.out.println("Account details initialized");
    }

    void displayDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
    }
}

public class UsingThis {
    public static void main(String[] args) {
        BankAccount account1 = new BankAccount();
        System.out.println("Account Details:");
        account1.displayDetails();
    }
}
