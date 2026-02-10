package payment;

/**
 * Demonstration-only documentation.
 *
 * <p>In a production application, this class typically depends on SDK/services such as:
 * <ul>
 *   <li>{@code com.paypal.sdk.PayPalClient}</li>
 *   <li>{@code com.company.notification.EmailService}</li>
 * </ul>
 *
 * <p>The real implementation would likely integrate with:
 * <ul>
 *   <li>External payment gateway APIs (PayPal, Stripe, Square)</li>
 *   <li>Database transactions</li>
 *   <li>Logging and monitoring</li>
 *   <li>Notification systems</li>
 *   <li>Security/encryption layers</li>
 * </ul>
 *
 * <p>This example is intentionally simplified to focus on the Open/Closed Principle (OCP).
 */
public class PaymentService {
    public void processPayment(String method, String cardNumber, String cvv, String email, double amount) {
        if (method == "paypal") {
            // This is an imitation of a PayPal payment.
            System.out.println("Payment of $" + amount + " using PayPal credential: " + email);
        } else if (method == "credit-card") {
            // This is an imitation of a credit-card payment.
            System.out.println("Payment of $" + amount + " using credit card number: " + cardNumber + " using cvv: " + cvv);
        }

        sendNotification("Payment of $" + amount + " received.", email);
    }

    private void sendNotification(String message, String email) {
        // Send notification
        System.out.println(message);
        // Log notification delivery
        System.out.println("Email sent to " + email);
    }
}
