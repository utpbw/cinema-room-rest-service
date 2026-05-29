package cinema;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * REST controller exposing cinema room endpoints.
 */
@RestController
public class CinemaController {

    private static final int ROWS = 9;
    private static final int COLUMNS = 9;

    /**
     * Returns the cinema room layout with all available seats.
     */
    @GetMapping("/seats")
    public CinemaRoom getSeats() {
        List<Seat> seats = new ArrayList<>();
        for (int row = 1; row <= ROWS; row++) {
            for (int col = 1; col <= COLUMNS; col++) {
                seats.add(new Seat(row, col));
            }
        }
        return new CinemaRoom(ROWS, COLUMNS, seats);
    }
}
