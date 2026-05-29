package cinema;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Manages cinema seat availability, ticket purchases, and refunds.
 */
@Service
public class CinemaService {

    static final int ROWS = 9;
    static final int COLUMNS = 9;

    private final ConcurrentHashMap<String, Seat> purchasedByPosition = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Seat> purchasedByToken = new ConcurrentHashMap<>();

    /** Returns all seats not yet purchased. */
    public List<Seat> getAvailableSeats() {
        List<Seat> seats = new ArrayList<>();
        for (int row = 1; row <= ROWS; row++) {
            for (int col = 1; col <= COLUMNS; col++) {
                if (!purchasedByPosition.containsKey(posKey(row, col))) {
                    seats.add(new Seat(row, col));
                }
            }
        }
        return seats;
    }

    /**
     * Marks the seat at the given position as purchased and returns a token response.
     *
     * @throws SeatAlreadyPurchasedException if the seat is already taken
     * @throws SeatOutOfBoundsException if row or column is outside the room
     */
    public PurchaseResponse purchase(int row, int column) {
        if (row < 1 || row > ROWS || column < 1 || column > COLUMNS) {
            throw new SeatOutOfBoundsException();
        }
        String posKey = posKey(row, column);
        Seat seat = new Seat(row, column);
        if (purchasedByPosition.putIfAbsent(posKey, seat) != null) {
            throw new SeatAlreadyPurchasedException();
        }
        PurchaseResponse response = new PurchaseResponse(seat);
        purchasedByToken.put(response.getToken(), seat);
        return response;
    }

    /**
     * Returns a previously purchased ticket identified by its token.
     *
     * @throws WrongTokenException if no purchase matches the given token
     */
    public Seat returnTicket(String token) {
        Seat seat = purchasedByToken.remove(token);
        if (seat == null) {
            throw new WrongTokenException();
        }
        purchasedByPosition.remove(posKey(seat.getRow(), seat.getColumn()));
        return seat;
    }

    /** Returns total income from all sold tickets. */
    public int getTotalIncome() {
        return purchasedByToken.values().stream().mapToInt(Seat::getPrice).sum();
    }

    /** Returns number of available (unsold) seats. */
    public int getAvailableCount() {
        return ROWS * COLUMNS - purchasedByPosition.size();
    }

    /** Returns number of purchased tickets. */
    public int getPurchasedCount() {
        return purchasedByPosition.size();
    }

    private static String posKey(int row, int column) {
        return row + ":" + column;
    }
}
