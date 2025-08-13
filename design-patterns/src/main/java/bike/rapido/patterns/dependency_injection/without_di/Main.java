package bike.rapido.patterns.dependency_injection.without_di;

public class Main {
    public static void main(String[] args) {
        OrderService orderService = new OrderService();

        orderService.createOrder(1, "Laptop", 999.99);
        System.out.println(orderService.getOrderById(1));
        orderService.updateOrderStatus(1, "Shipped");
        orderService.deleteOrder(1);
        orderService.cleanup();
    }
}
