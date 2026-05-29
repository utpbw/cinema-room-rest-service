package cinema;

/** Thrown when a customer attempts to purchase a seat that is already taken. */
public class SeatAlreadyPurchasedException extends RuntimeException {
    public SeatAlreadyPurchasedException() {
        super("The ticket has been already purchased!");
    }
}
