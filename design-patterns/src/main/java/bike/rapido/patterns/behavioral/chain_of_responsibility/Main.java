package bike.rapido.patterns.behavioral.chain_of_responsibility;

public class Main {
    public static void main(String[] args) {
        Handler chain = Handler.link(
                new AuthenticationHandler(),
                new AuthorizationHandler(),
                new ValidationHandler()
        );

        String request = "requestBody";
        System.out.println(chain.process(request));
    }
}
