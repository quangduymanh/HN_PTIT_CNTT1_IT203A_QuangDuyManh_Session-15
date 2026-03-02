package Session15.Bai06;
public class Ticket {
    private int ticketNumber;
    private String issuedTime;
    public Ticket(int ticketNumber, String issuedTime) {
        this.ticketNumber = ticketNumber;
        this.issuedTime = issuedTime;
    }
    @Override
    public String toString() {
        return "So: " + ticketNumber + " - " + issuedTime;
    }
}