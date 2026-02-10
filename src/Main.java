import payment.PaymentService;

public class Main {
    public static void main(String[] args) {
        PaymentService service = new PaymentService();
        service.processPayment("user@example.com", 2.0);
    }
}