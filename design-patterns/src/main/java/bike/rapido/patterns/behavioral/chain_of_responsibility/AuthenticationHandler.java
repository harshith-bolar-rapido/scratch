package bike.rapido.patterns.behavioral.chain_of_responsibility;

public class AuthenticationHandler extends Handler {

    @Override
    boolean process(String message) {
        System.out.println("Performing authentication on: " + message);
        return processNext(message);
    }
}
