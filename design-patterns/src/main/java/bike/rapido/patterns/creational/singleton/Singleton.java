package bike.rapido.patterns.creational.singleton;

public class Singleton {
    private static Singleton singleton;
    private String value;

    private Singleton() {
        // private constructor to prevent instantiation from outside the class
    }

    public static Singleton getSingleton(String value) {
        if(singleton == null) {
            // If the singleton instance doesn't exist, create a new one.
            singleton = new Singleton();
            singleton.value = value;
        }
        return singleton;
    }

    public String getValue() {
        return value;
    }
}
