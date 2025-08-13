package bike.rapido.patterns.dependency_injection.with_di;

public class PostgreSQLDatabase implements Database {
    
    @Override
    public void connect() {
        System.out.println("Connecting to PostgreSQL database...");
    }
    
    @Override
    public void disconnect() {
        System.out.println("Disconnecting from PostgreSQL database...");
    }
    
    @Override
    public String select(String query) {
        System.out.println("Executing PostgreSQL SELECT: " + query);
        return "PostgreSQL result for: " + query;
    }
    
    @Override
    public void insert(String table, String data) {
        System.out.println("Executing PostgreSQL INSERT into " + table + ": " + data);
    }
    
    @Override
    public void update(String table, String data, String condition) {
        System.out.println("Executing PostgreSQL UPDATE on " + table + " set " + data + " where " + condition);
    }
    
    @Override
    public void delete(String table, String condition) {
        System.out.println("Executing PostgreSQL DELETE from " + table + " where " + condition);
    }
}
