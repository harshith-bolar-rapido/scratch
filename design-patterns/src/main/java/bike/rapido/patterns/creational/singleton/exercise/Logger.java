package bike.rapido.patterns.creational.singleton.exercise;
import java.text.SimpleDateFormat;
import java.util.*;

public class Logger {
    private static Logger logger_instance;

    private Logger() {

    }

    public static Logger getInstance() {
        if (logger_instance == null) {
            logger_instance = new Logger();

        }
        return logger_instance;
    }

    public String log(String message) {
        SimpleDateFormat dateFormat;
        dateFormat = new SimpleDateFormat("MMM dd yyyy");
        String currentDate = dateFormat.format(new Date());
        return currentDate + ": " + message;
    }
}