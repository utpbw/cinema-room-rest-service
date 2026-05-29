package cinema;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * REST controller exposing cinema room endpoints for seat listing, purchase, return, and statistics.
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

    /** Purchases the ticket for the specified seat, returning a token and seat details. */
    @PostMapping("/purchase")
    public ResponseEntity<?> purchase(@RequestBody Map<String, Integer> body) {
        int row = body.getOrDefault("row", 0);
        int column = body.getOrDefault("column", 0);
        try {
            return ResponseEntity.ok(cinemaService.purchase(row, column));
        } catch (SeatOutOfBoundsException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorResponse(e.getMessage()));
        } catch (SeatAlreadyPurchasedException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorResponse(e.getMessage()));
        }
    }

    /** Refunds a ticket identified by its purchase token, making the seat available again. */
    @PostMapping("/return")
    public ResponseEntity<?> returnTicket(@RequestBody Map<String, String> body) {
        String token = body.getOrDefault("token", "");
        try {
            Seat seat = cinemaService.returnTicket(token);
            return ResponseEntity.ok(new ReturnResponse(seat));
        } catch (WrongTokenException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorResponse(e.getMessage()));
        }
    }

    /** Returns theatre statistics; requires the correct password query parameter. */
    @GetMapping("/stats")
    public ResponseEntity<?> getStats(@RequestParam(value = "password", required = false) String password) {
        if (!"super_secret".equals(password)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ErrorResponse("The password is wrong!"));
        }
        return ResponseEntity.ok(Map.of(
                "income", cinemaService.getTotalIncome(),
                "available", cinemaService.getAvailableCount(),
                "purchased", cinemaService.getPurchasedCount()
        ));
    }
}
