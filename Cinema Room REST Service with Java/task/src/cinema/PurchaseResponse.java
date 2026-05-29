package cinema;

import java.util.UUID;

/** Response body for a successful ticket purchase, containing a token for future refunds. */
public class PurchaseResponse {
    private String token;
    private Seat ticket;

    public PurchaseResponse(Seat ticket) {
        this.token = UUID.randomUUID().toString();
        this.ticket = ticket;
    }

    public String getToken() {
        return token;
    }

    public Seat getTicket() {
        return ticket;
    }
}
