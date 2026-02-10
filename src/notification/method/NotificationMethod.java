package notification.method;

public abstract class NotificationMethod {

    private final String tag;
    private final String address;

    public NotificationMethod(String tag, String address) {
        this.tag = tag;
        this.address = address;

    }

    public final void sendNotification(String message) {
        logNotification();
        deliver(message);
    }

    private void logNotification() {
        System.out.println(tag + " notification sent to " + address);
    }

    protected abstract void deliver(String message);
}
