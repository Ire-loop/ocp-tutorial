package payment.method;

public class PayPal implements PaymentMethod {

    private final String email;

    public PayPal(String email) {

        this.email = email;

    }

    @Override
    public void pay(double amount) {
        // This is an imitation of a PayPal payment.
        System.out.println("Pay " + amount + " via paypal using " + email + " ...");
    }
}
