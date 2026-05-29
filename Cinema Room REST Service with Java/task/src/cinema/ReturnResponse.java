package cinema;

/** Response body when a ticket is successfully returned. */
public class ReturnResponse {
    private Seat ticket;

    public ReturnResponse(Seat ticket) {
        this.ticket = ticket;
    }

    public Seat getTicket() {
        return ticket;
    }
}
