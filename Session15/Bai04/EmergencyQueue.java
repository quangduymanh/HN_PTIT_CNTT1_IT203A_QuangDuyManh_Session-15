package Session15.Bai04;
import java.util.PriorityQueue;
import java.util.Comparator;
public class EmergencyQueue {
    private PriorityQueue<EmergencyPatient> queue;
    private long counter = 0;

    public EmergencyQueue() {
        queue = new PriorityQueue<>(new Comparator<EmergencyPatient>() {
            @Override
            public int compare(EmergencyPatient p1, EmergencyPatient p2) {
                if (p1.getPriority() != p2.getPriority()) {
                    return p1.getPriority() - p2.getPriority();
                }
                return Long.compare(p1.getOrder(), p2.getOrder());
            }
        });
    }
    public void addPatient(EmergencyPatient p) {
        p.setOrder(counter++);
        queue.offer(p);
        System.out.println("Da them benh nhan:");
        System.out.println(p);
        displayQueue();
    }
    public EmergencyPatient callNextPatient() {
        if (queue.isEmpty()) {
            System.out.println("Khong con benh nhan nao!");
            return null;
        }
        EmergencyPatient p = queue.poll();
        System.out.println("Dang kham:");
        System.out.println(p);
        displayQueue();
        return p;
    }
    public void displayQueue() {
        System.out.println("Danh sach cho kham");
        if (queue.isEmpty()) {
            System.out.println("Khong co benh nhan nao.");
        } else {
            for (EmergencyPatient p : queue) {
                System.out.println(p);
            }
        }
    }
}