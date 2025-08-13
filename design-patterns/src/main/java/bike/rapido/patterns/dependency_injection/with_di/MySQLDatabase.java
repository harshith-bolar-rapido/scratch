package bike.rapido.patterns.dependency_injection.with_di;

public class MySQLDatabase implements Database {
    
    @Override
    public void connect() {
        System.out.println("Connecting to MySQL database...");
    }
    
    @Override
    public void disconnect() {
        System.out.println("Disconnecting from MySQL database...");
    }
    
    @Override
    public String select(String query) {
        System.out.println("Executing MySQL SELECT: " + query);
        return "MySQL result for: " + query;
    }
    
    @Override
    public void insert(String table, String data) {
        System.out.println("Executing MySQL INSERT into " + table + ": " + data);
    }
    
    @Override
    public void update(String table, String data, String condition) {
        System.out.println("Executing MySQL UPDATE on " + table + " set " + data + " where " + condition);
    }
    
    @Override
    public void delete(String table, String condition) {
        System.out.println("Executing MySQL DELETE from " + table + " where " + condition);
    }
}
