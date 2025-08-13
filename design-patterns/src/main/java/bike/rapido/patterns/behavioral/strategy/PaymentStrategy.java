package bike.rapido.patterns.behavioral.strategy;

public interface PaymentStrategy {
    void processPayment(double amount);
    
    // Default method to reduce boilerplate
    default String getStrategyName() {
        return this.getClass().getSimpleName().replace("Strategy", "");
    }
}
