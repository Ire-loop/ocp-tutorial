package notification;

import notification.method.NotificationMethod;

import java.util.List;

public class NotificationService {
    public void sendNotification(List<NotificationMethod> methods, String message) {
        methods.forEach(
                method -> {
                    method.sendNotification(message);
                }
        );
    }
}
