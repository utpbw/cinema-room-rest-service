package cinema;

/** Thrown when a refund is requested with a token that does not match any purchased ticket. */
public class WrongTokenException extends RuntimeException {
    public WrongTokenException() {
        super("Wrong token!");
    }
}
