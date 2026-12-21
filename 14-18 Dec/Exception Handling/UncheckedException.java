public class UncheckedException {
    public static void main(String[] args) {

        int a = 10;
        int b = 0;

        int result = a / b;

        System.out.println(result);
    }
}


// The compiler allows this program to compile because ArithmeticException is unchecked.
// However, when Java executes 10 / 0, the exception occurs at runtime.
// We can still handle an unchecked exception using try-catch; it simply isn't compulsory.