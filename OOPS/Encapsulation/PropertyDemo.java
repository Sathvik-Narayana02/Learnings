package Encapsulation;
class User {
    private String username;
    private String password;

    // Read-only property
    public String getUsername() {
        return username;
    }

    // Write-only property
    public void setPassword(String password) {
        this.password = password;
    }

    public boolean checkPassword(String input) {
        return password.equals(input);
    }

    public void setUsername(String username) {
        this.username = username;
    }
}

public class PropertyDemo {
    public static void main(String[] args) {

        User user = new User();

        user.setUsername("Sathvik");
        user.setPassword("java123");

        System.out.println("Username: " + user.getUsername());
        System.out.println("Password correct: "
                + user.checkPassword("java123"));
    }
}
