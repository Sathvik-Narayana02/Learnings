public class CustomUncheckedException {

    static void deposit(double amount) {

        if (amount <= 0) {
            throw new InvalidAmountException(
                "Deposit amount must be greater than zero"
            );
        }

        System.out.println("Deposit successful: " + amount);
    }

    public static void main(String[] args) {

        try {
            deposit(-500);
        }
        catch (InvalidAmountException e) {
            System.out.println(e.getMessage());
        }
    }
}