package bike.rapido.patterns.behavioral.strategy.withoutpattern;

/**
 * Implementation of a payment processor without using any design pattern.
 *
 1. Violates the Open/Closed Principle: If we need to add a new payment method or modify an existing one,
    we have to modify the existing class, which can introduce errors and impact existing code.
 2. Not easily extensible: Adding more payment methods requires modifying the if-else statement in the
    processPayment() method, making the class harder to maintain as new payment types are added.
 3. High coupling: The class is tightly coupled to specific payment types, making it difficult to switch
    or swap payment implementations without affecting other parts of the code.
 4. Difficult to test: Testing different payment scenarios becomes challenging due to the lack of separation
    of concerns and the direct dependency on the switch statement.
 */

public class PaymentProcessorWithoutPattern {
    private String paymentType;

    public void processPayment(double amount) {
        if (paymentType.equals("CREDIT_CARD")) {
            System.out.println("Processing credit card payment of amount " + amount);
        } else if (paymentType.equals("DEBIT_CARD")) {
            System.out.println("Processing debit card payment of amount " + amount);
        } else if (paymentType.equals("PAYPAL")) {
            System.out.println("Processing PayPal payment of amount " + amount);
        } else {
            throw new IllegalArgumentException("Invalid payment type");
        }
    }

    public void setPaymentType(String paymentType) {
        this.paymentType = paymentType;
    }
}