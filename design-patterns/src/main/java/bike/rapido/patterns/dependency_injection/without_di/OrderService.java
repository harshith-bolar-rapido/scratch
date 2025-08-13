package bike.rapido.patterns.dependency_injection.without_di;

// Business layer
public class OrderService {
    private final MySQLDatabase database;
    
    public OrderService() {
        this.database = new MySQLDatabase();
        database.connect();
    }
    
    public String getOrderById(int orderId) {
        String query = "SELECT * FROM orders WHERE id = " + orderId;
        return database.select(query);
    }
    
    public void createOrder(int userId, String product, double amount) {
        String data = "user_id=" + userId + ", product='" + product + "', amount=" + amount;
        database.insert("orders", data);
    }
    
    public void updateOrderStatus(int orderId, String status) {
        String data = "status='" + status + "'";
        String condition = "id = " + orderId;
        database.update("orders", data, condition);
    }
    
    public void deleteOrder(int orderId) {
        String condition = "id = " + orderId;
        database.delete("orders", condition);
    }
    
    public void cleanup() {
        database.disconnect();
    }
}
