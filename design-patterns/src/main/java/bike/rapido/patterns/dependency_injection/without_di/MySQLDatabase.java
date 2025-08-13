package bike.rapido.patterns.dependency_injection.without_di;

// Implementation later
public class MySQLDatabase {
    
    public void connect() {
        System.out.println("Connecting to MySQL database...");
    }
    
    public void disconnect() {
        System.out.println("Disconnecting from MySQL database...");
    }
    
    public String select(String query) {
        System.out.println("Executing MySQL SELECT: " + query);
        return "MySQL result for: " + query;
    }
    
    public void insert(String table, String data) {
        System.out.println("Executing MySQL INSERT into " + table + ": " + data);
    }
    
    public void update(String table, String data, String condition) {
        System.out.println("Executing MySQL UPDATE on " + table + " set " + data + " where " + condition);
    }
    
    public void delete(String table, String condition) {
        System.out.println("Executing MySQL DELETE from " + table + " where " + condition);
    }
}

