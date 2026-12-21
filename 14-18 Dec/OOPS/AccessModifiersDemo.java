
class AccessExample {

    public String publicMessage = "Public variable";

    private String privateMessage = "Private variable";

    protected String protectedMessage = "Protected variable";

    String defaultMessage = "Default variable";

    public void displayPrivateMessage() {
        System.out.println(privateMessage);
    }
}

public class AccessModifiersDemo {

    public static void main(String[] args) {

        AccessExample obj = new AccessExample();

        System.out.println(obj.publicMessage);

        // Private member accessed through a public method
        obj.displayPrivateMessage();

        System.out.println(obj.protectedMessage);

        System.out.println(obj.defaultMessage);
    }
}
