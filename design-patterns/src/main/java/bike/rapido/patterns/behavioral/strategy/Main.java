package bike.rapido.patterns.behavioral.strategy;

public class Main {
    public static void main(String[] args) {
        // Create shopping cart and add items
        ShoppingCart cart = new ShoppingCart();
        cart.addItem(new Item("1234", 10));
        cart.addItem(new Item("5678", 40));
        
        System.out.println("Shopping cart created with " + cart.getItemCount() + " items");
        System.out.println("---");

        // Demonstrate different payment strategies
        System.out.println("Testing different payment strategies:");
        cart.pay(new PaypalStrategy());
        cart.pay(new CreditCardStrategy());
        cart.pay(new DebitCardStrategy());
        
        System.out.println("---");
        System.out.println("Strategy pattern allows us to switch payment methods at runtime!");
    }
}
