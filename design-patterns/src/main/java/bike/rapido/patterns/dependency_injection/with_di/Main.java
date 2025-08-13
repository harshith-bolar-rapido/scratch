package bike.rapido.patterns.dependency_injection.with_di;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Using MySQL Database ---");
        Database mysqlDb = new MySQLDatabase();
        OrderService orderServiceWithMySQL = new OrderService(mysqlDb);
        orderServiceWithMySQL.createOrder(1, "Laptop", 999.99);
        System.out.println(orderServiceWithMySQL.getOrderById(1));
        orderServiceWithMySQL.cleanup();
        
        System.out.println("--- Switching to PostgreSQL Database ---");
        Database postgresDb = new PostgreSQLDatabase();
        OrderService orderServiceWithPostgres = new OrderService(postgresDb);
        orderServiceWithPostgres.createOrder(2, "Phone", 599.99);
        System.out.println(orderServiceWithPostgres.getOrderById(2));
        orderServiceWithPostgres.cleanup();
    }
}
