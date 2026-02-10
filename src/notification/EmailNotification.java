package notification;

public class EmailNotification {
    void sendNotification(String message, String email) {
        // Send notification
        System.out.println(message);
        // Log notification delivery
        System.out.println("Email sent to " + email);
    }
}
