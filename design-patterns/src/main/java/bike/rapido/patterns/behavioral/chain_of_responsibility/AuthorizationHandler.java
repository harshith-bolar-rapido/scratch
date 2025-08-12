package bike.rapido.patterns.behavioral.chain_of_responsibility;

public class AuthorizationHandler extends Handler {

    @Override
    boolean process(String message) {
        System.out.println("Performing authorization on: " + message);
        return processNext(message);
    }
}
