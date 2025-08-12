package bike.rapido.patterns.creational.singleton.exercise;

// This class represents a Singleton pattern implementation.
// Singleton ensures that only one instance of the class can exist at a time.

import bike.rapido.patterns.creational.singleton.exercise.Logger;

public class Main {
    public static void main(String[] args) {

        Logger logger = Logger.getInstance();
        System.out.println(logger.log("Database connection created"));

        Logger newlogger = Logger.getInstance();
        System.out.println(newlogger.log("Message"));
    }
}
