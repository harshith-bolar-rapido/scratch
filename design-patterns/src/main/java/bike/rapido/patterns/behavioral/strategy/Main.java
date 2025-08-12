package bike.rapido.patterns.behavioral.strategy;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();

        Item item1 = new Item("1234",10);
        Item item2 = new Item("5678",40);

        cart.addItem(item1);
        cart.addItem(item2);

        cart.pay(new PaypalStrategy());
        cart.pay(new CreditCardStrategy());
        cart.pay(new DebitCardStrategy());
    }
}
