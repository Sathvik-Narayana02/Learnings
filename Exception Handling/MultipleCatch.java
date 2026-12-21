public class MultipleCatch {
    public static void main(String[] args) {

        try {
            int[] numbers = {10, 20, 30};

            int result = 10 / 0;

            System.out.println(numbers[5]);
            System.out.println(result);
        }
        catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid array index");
        }

        System.out.println("Program completed");
    }
}