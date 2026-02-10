package notification.method;

public class SmsNotification extends NotificationMethod {

    private final static String TAG = "SMS";

    public SmsNotification(String mobileNumber) {
        super(TAG, mobileNumber);
    }

    @Override
    protected void deliver(String message) {
        // This is an imitation of SMS message delivery
        System.out.println(message);
    }
}
