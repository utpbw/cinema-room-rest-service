package cinema;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Manages cinema seat availability and ticket purchases.
 */
@Service
public class CinemaService {

    static final int ROWS = 9;
    static final int COLUMNS = 9;

    private final ConcurrentHashMap<String, Seat> purchasedSeats = new ConcurrentHashMap<>();

    /** Returns all seats not yet purchased. */
    public List<Seat> getAvailableSeats() {
        List<Seat> seats = new ArrayList<>();
        for (int row = 1; row <= ROWS; row++) {
            for (int col = 1; col <= COLUMNS; col++) {
                if (!purchasedSeats.containsKey(key(row, col))) {
                    seats.add(new Seat(row, col));
                }
            }
        }
        return seats;
    }

    /**
     * Marks the seat at the given position as purchased.
     *
     * @throws SeatAlreadyPurchasedException if the seat is already taken
     * @throws SeatOutOfBoundsException if row or column is outside the room
     */
    public Seat purchase(int row, int column) {
        if (row < 1 || row > ROWS || column < 1 || column > COLUMNS) {
            throw new SeatOutOfBoundsException();
        }
        String k = key(row, column);
        Seat seat = new Seat(row, column);
        if (purchasedSeats.putIfAbsent(k, seat) != null) {
            throw new SeatAlreadyPurchasedException();
        }
        return seat;
    }

    private static String key(int row, int column) {
        return row + ":" + column;
    }
}
