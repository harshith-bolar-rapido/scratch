package bike.rapido.patterns.behavioral.strategy;

public class PaypalStrategy implements PaymentStrategy {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing " + getStrategyName() + " payment of amount " + amount);
    }
}
