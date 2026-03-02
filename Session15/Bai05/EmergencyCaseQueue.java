package Session15.Bai05;
import java.util.LinkedList;
import java.util.Queue;
public class EmergencyCaseQueue {
    private Queue<EmergencyCase> cases;
    public EmergencyCaseQueue() {
        cases = new LinkedList<>();
    }
    public void addCase(EmergencyCase c) {
        cases.offer(c);
        System.out.println("Da tiep nhan benh nhan:");
        System.out.println(c.getPatient());
    }
    public EmergencyCase getNextCase() {
        if (cases.isEmpty()) {
            System.out.println("Khong con ca cap cuu nao!");
            return null;
        }
        EmergencyCase c = cases.poll();
        System.out.println("Dang xu ly benh nhan:");
        System.out.println(c.getPatient());
        return c;
    }
}