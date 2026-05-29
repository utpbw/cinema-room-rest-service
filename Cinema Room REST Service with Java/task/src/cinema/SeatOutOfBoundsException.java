package cinema;

/** Thrown when a requested seat position is outside the cinema room dimensions. */
public class SeatOutOfBoundsException extends RuntimeException {
    public SeatOutOfBoundsException() {
        super("The number of a row or a column is out of bounds!");
    }
}
