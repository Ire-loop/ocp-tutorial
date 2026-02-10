import payment.PaymentService;

public class Main {
    public static void main(String[] args) {
        PaymentService service = new PaymentService();
        // payment via paypal method
        service.processPayment("paypal", "", "", "user@example.com", 2.0);
        // payment via credit card method
        service.processPayment("credit-card", "4111-1111-1111-1111", "065", "user@example.com", 2.0);
    }
}