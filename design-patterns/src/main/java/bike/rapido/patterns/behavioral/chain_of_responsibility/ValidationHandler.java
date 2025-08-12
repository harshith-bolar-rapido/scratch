package bike.rapido.patterns.behavioral.chain_of_responsibility;

public class ValidationHandler extends Handler {

    @Override
    boolean process(String message) {
        System.out.println("Performing validation on: " + message);
        return processNext(message);
    }
}
