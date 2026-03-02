package Session15.Bai06;
import java.util.LinkedList;
import java.util.Queue;
public class TicketSystem {
    private Queue<Ticket> ticketQueue;
    private int currentNumber;
    public TicketSystem() {
        ticketQueue = new LinkedList<>();
        currentNumber = 1;
    }
    public void issueTicket(String time) {
        ticketQueue.offer(new Ticket(currentNumber++, time));
    }
    public Ticket callNext() {
        if (ticketQueue.isEmpty()) return null;
        return ticketQueue.poll();
    }
}