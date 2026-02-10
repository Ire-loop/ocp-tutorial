package notification.method;

public class EmailNotification extends NotificationMethod {

    private final static String TAG = "Email";

    public EmailNotification(String email) {
        super(TAG, email);
    }

    @Override
    protected void deliver(String message) {
        // This is an imitation of email message delivery
        System.out.println(message);
    }
}
