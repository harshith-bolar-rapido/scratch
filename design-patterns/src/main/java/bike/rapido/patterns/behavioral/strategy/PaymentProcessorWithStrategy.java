package bike.rapido.patterns.behavioral.strategy;

public class PaymentProcessorWithStrategy {
    private PaymentStrategy paymentStrategy;

    public PaymentProcessorWithStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void processPayment(double amount) {
        paymentStrategy.processPayment(amount);
    }
}
