package payment;

import notification.EmailNotifier;

/**
 * Demonstration-only documentation.
 *
 * <p>In a production application, this class typically depends on SDK/services such as:
 * <ul>
 *   <li>{@code com.paypal.sdk.PayPalClient}</li>
 *   <li>{@code com.company.notification.EmailNotifier}</li>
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

    private static EmailNotifier emailNotifier;
    public void processPayment(String email, double amount) {
        // Process payment through PayPal
        // This is an imitation of payment through PayPal
        System.out.println("Payment of $" + amount + " using PayPal credential: " + email);
        emailNotifier.sendNotification("Payment of $" + amount + " received.", email);
    }
}
