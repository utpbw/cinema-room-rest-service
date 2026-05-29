package cinema;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * REST controller exposing cinema room endpoints for seat listing and ticket purchase.
 */
@RestController
public class CinemaController {

    private final CinemaService cinemaService;

    public CinemaController(CinemaService cinemaService) {
        this.cinemaService = cinemaService;
    }

    /** Returns the cinema room layout with all currently available seats. */
    @GetMapping("/seats")
    public CinemaRoom getSeats() {
        return new CinemaRoom(CinemaService.ROWS, CinemaService.COLUMNS, cinemaService.getAvailableSeats());
    }

    /** Purchases the ticket for the specified seat, returning the seat with its price. */
    @PostMapping("/purchase")
    public ResponseEntity<?> purchase(@RequestBody Map<String, Integer> body) {
        int row = body.getOrDefault("row", 0);
        int column = body.getOrDefault("column", 0);
        try {
            Seat seat = cinemaService.purchase(row, column);
            return ResponseEntity.ok(seat);
        } catch (SeatOutOfBoundsException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorResponse(e.getMessage()));
        } catch (SeatAlreadyPurchasedException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorResponse(e.getMessage()));
        }
    }
}
