package notification;

public class NotificationService {

    private final String email;

    public NotificationService(String email) {
        this.email = email;
    }

    public void sendNotification(String message) {
        // Send notification
        System.out.println(message);
        // Log notification delivery
        System.out.println("Email sent to " + email);
    }
}
