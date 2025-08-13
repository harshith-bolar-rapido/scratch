package bike.rapido.patterns.behavioral.strategy;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private final List<Item> items = new ArrayList<>();

    public void addItem(Item item) {
        items.add(item);
    }

    public void removeItem(Item item) {
        items.remove(item);
    }

    public int calculateTotal() {
        return items.stream()
                .mapToInt(Item::getPrice)
                .sum();
    }

    public void pay(PaymentStrategy paymentMethod) {
        int amount = calculateTotal();
        System.out.println("Total amount: " + amount);
        paymentMethod.processPayment(amount);
    }

    public int getItemCount() {
        return items.size();
    }
}