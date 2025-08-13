package bike.rapido.patterns.dependency_injection.with_di;

public interface Database {
    void connect();
    void disconnect();
    String select(String query);
    void insert(String table, String data);
    void update(String table, String data, String condition);
    void delete(String table, String condition);
}
