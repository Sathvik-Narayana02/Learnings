package polymorphism;

class Notification {
    void send() {
        System.out.println("Sending a notification...");
    }
}

class EmailNotification extends Notification {
    @Override
    void send() {
        System.out.println("Sending notification through Email.");
    }
}

class SMSNotification extends Notification {
    @Override
    void send() {
        System.out.println("Sending notification through SMS.");
    }
}

public class MethodOverriding {
    public static void main(String[] args) {
        Notification n1 = new EmailNotification();
        Notification n2 = new SMSNotification();
        n1.send();
        n2.send();
    }
}
