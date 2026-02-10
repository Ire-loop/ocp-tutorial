package payment.method;

public class CreditCard implements PaymentMethod {

    private final String cardNumber;
    private final String cvv;

    public CreditCard(String cardNumber, String cvv) {
        this.cvv = cvv;
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay(double amount) {
        // This is an imitation of a credit-card payment.
        System.out.println("Pay " + amount + " via credit card number: " + cardNumber + " using cvv: " + cvv + " ...");
    }
}
