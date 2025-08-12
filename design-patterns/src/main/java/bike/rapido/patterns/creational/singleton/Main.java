package bike.rapido.patterns.creational.singleton;

// This class represents a Singleton pattern implementation.
// Singleton ensures that only one instance of the class can exist at a time.

public class Main {
    public static void main(String[] args) {
        // We create a new singleton object using the method getSingleton, passing "test1" as the argument.
        Singleton singleton = Singleton.getSingleton("test1");

        // We print the value stored in the singleton instance, which should be "test1".
        System.out.println(singleton.getValue());

        // Since Singleton pattern prevents creating a new instance, the method getSingleton("test2") will not create a new instance.
        // Instead, it will return the already existing singleton instance with "test1" as its value.
        Singleton singletonNew = Singleton.getSingleton("test2");

        // We print the value of the second singleton instance, which should still be "test1".
        System.out.println(singletonNew.getValue());
    }
}
