package Open_Closed_Principle;

abstract class PaymentProcessor {
    public abstract void processPayment(double amount); // Pure virtual function
}

// Base Class (PaymentProcessor): An abstract class that defines a common interface (processPayment) for all payment processors.