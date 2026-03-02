package Session15.Bai02;
import java.util.LinkedList;
import java.util.Queue;
public class PatientQueue {
    private Queue<Patient> queue;
    public PatientQueue() {
        queue = new LinkedList<>();
    }
    public void addPatient(Patient p) {
        queue.offer(p);
        System.out.println("Da them benh nhan vao hang doi:");
        System.out.println(p);
        displayQueue();
    }
    public Patient callNextPatient() {
        if (isEmpty()) {
            System.out.println("Khong co benh nhan nao dang cho!");
            return null;
        }
        Patient p = queue.poll();
        System.out.println("Dang goi benh nhan:");
        System.out.println(p);
        displayQueue();
        return p;
    }
    public Patient peekNextPatient() {
        if (isEmpty()) {
            System.out.println("Hang doi rong!");
            return null;
        }
        return queue.peek();
    }
    public boolean isEmpty() {
        return queue.isEmpty();
    }
    public void displayQueue() {
        System.out.println("Danh sach benh nhan dang cho");
        if (queue.isEmpty()) {
            System.out.println("Khong con benh nhan nao.");
        } else {
            for (Patient p : queue) {
                System.out.println(p);
            }
        }
    }
}