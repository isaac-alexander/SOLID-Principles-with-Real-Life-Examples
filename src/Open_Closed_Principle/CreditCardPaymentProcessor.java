package Open_Closed_Principle;

public class CreditCardPaymentProcessor extends PaymentProcessor {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing credit card payment of $" + amount);
    }
}

// CreditCardPaymentProcessor: Implements payment processing specifically for credit card transactions.
