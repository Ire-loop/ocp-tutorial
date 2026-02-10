import notification.NotificationService;
import payment.PaymentService;
import payment.method.CreditCard;

public class Main {
    private final static String CREDIT_CARD_NUMBER = "4444-1111-1111-2222";
    private final static String CREDIT_CARD_CVV = "065";
    private final static String USER_EMAIL = "user@example.com";
    private final static double AMOUNT = 5.99;

    public static void main(String[] args) {
        PaymentService service = new PaymentService();
        service.processPayment(new CreditCard(CREDIT_CARD_NUMBER, CREDIT_CARD_CVV), AMOUNT);

        NotificationService notificationService = new NotificationService(USER_EMAIL);
        notificationService.sendNotification("Payment of " + AMOUNT + " received.");
    }
}