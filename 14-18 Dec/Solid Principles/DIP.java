// ==========================================
// 1. ABSTRACTION (The contract both depend on)
// ==========================================
interface MessageSender {
    void sendMessage(String recipient, String message);
}

// ==========================================
// 2. LOW-LEVEL MODULES (Implementations)
// ==========================================
class EmailSender implements MessageSender {
    @Override
    public void sendMessage(String recipient, String message) {
        System.out.println("Sending Email to " + recipient + ": " + message);
        // Real logic to connect to SMTP server...
    }
}

class SMSSender implements MessageSender {
    @Override
    public void sendMessage(String recipient, String message) {
        System.out.println("Sending SMS to " + recipient + ": " + message);
        // Real logic to connect to SMS gateway...
    }
}

// ==========================================
// 3. HIGH-LEVEL MODULE (Depends on Abstraction, not concrete senders)
// ==========================================
class NotificationService {
    // High-level module depends on the abstraction (MessageSender interface)
    private final MessageSender messageSender;

    // Dependency Injection via Constructor
    public NotificationService(MessageSender messageSender) {
        this.messageSender = messageSender;
    }

    public void notifyUser(String recipient, String message) {
        // Business logic doesn't care if it's Email, SMS, or Push Notification
        messageSender.sendMessage(recipient, message);
    }
}

// ==========================================
// 4. MAIN APPLICATION (Wiring dependencies)
// ==========================================
public class DIP {
    public static void main(String[] args) {
        // We can easily swap out the low-level implementation 
        // without changing a single line of code inside NotificationService.

        System.out.println("--- Using Email ---");
        MessageSender emailSender = new EmailSender();
        NotificationService emailService = new NotificationService(emailSender);
        emailService.notifyUser("alice@example.com", "Your password has been reset.");

        System.out.println("\n--- Using SMS ---");
        MessageSender smsSender = new SMSSender();
        NotificationService smsService = new NotificationService(smsSender);
        smsService.notifyUser("+1234567890", "Your verification code is 4829.");
    }
}