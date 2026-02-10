package payment;

import payment.method.PaymentMethod;

public class PaymentService {

    public void processPayment(PaymentMethod paymentMethod, double amount) {
        // Actual implementation would need a try - catch block
        paymentMethod.pay(amount);
    }
}
