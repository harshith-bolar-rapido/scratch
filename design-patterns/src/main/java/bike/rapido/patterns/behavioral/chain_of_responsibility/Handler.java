package bike.rapido.patterns.behavioral.chain_of_responsibility;

public abstract class Handler {
    private Handler next;

    abstract boolean process(String message);

    /**
     * Builds chains of handlers
     */
    public static Handler link(Handler first, Handler... chain) {
        Handler head = first;
        for (Handler nextInChain: chain) {
            head.next = nextInChain;
            head = nextInChain;
        }
        return first;
    }

    /**
     * Runs check on the next object in chain or ends traversing if we're in
     * last object in chain.
     */
    protected Boolean processNext(String message) {
        if (next == null) {
            return true;
        }
        return next.process(message);
    }
}
