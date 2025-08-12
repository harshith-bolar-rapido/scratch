package bike.rapido.patterns.behavioral.strategy;

public class DebitCardStrategy implements PaymentStrategy {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing debit card payment of amount " + amount);
    }
}
