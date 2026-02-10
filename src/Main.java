import notification.NotificationService;
import notification.method.EmailNotification;
import notification.method.SmsNotification;
import payment.PaymentService;
import payment.method.CreditCard;
import validator.ValidatorService;
import validator.method.CvvValidator;
import validator.method.EmailValidator;
import validator.method.PhoneValidator;

import java.util.List;

public class Main {
    private final static String CREDIT_CARD_NUMBER = "4444-1111-1111-2222";
    private final static String CREDIT_CARD_CVV = "065";
    private final static String USER_EMAIL = "user@example.com";
    private final static String USER_PHONE = "1234567890";
    private final static double AMOUNT = 5.99;

    public static void main(String[] args) {
        ValidatorService validatorService = new ValidatorService();
        boolean isValid = validatorService.isPaymentValid(
                List.of(
                        new CvvValidator(CREDIT_CARD_CVV),
                        new EmailValidator(USER_EMAIL),
                        new PhoneValidator(USER_PHONE)
                )
        );

        if (!isValid) return;

        PaymentService paymentService = new PaymentService();
        paymentService.processPayment(new CreditCard(CREDIT_CARD_NUMBER, CREDIT_CARD_CVV), AMOUNT);

        NotificationService notificationService = new NotificationService();
        notificationService.sendNotification(
                List.of(
                        new EmailNotification(USER_EMAIL),
                        new SmsNotification(USER_PHONE)
                ),
                "Payment of " + AMOUNT + " received."
        );
    }
}