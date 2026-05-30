package Open_Closed_Principle;

public class PayPalPaymentProcessor extends PaymentProcessor {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing PayPal payment of $" + amount);
    }
}

// PayPalPaymentProcessor: Extends functionality by handling PayPal payment processing.
