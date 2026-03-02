package Session15.Bai06;
import java.util.LinkedList;
import java.util.Queue;
public class PatientWaitingQueue {
    private Queue<Patient> waitingQueue;
    private int totalPatients;
    public PatientWaitingQueue() {
        waitingQueue = new LinkedList<>();
        totalPatients = 0;
    }
    public void addPatient(Patient p) {
        waitingQueue.offer(p);
        totalPatients++;
    }
    public Patient callNextPatient() {
        if (waitingQueue.isEmpty()) return null;
        totalPatients--;
        return waitingQueue.poll();
    }
    public int getTotalPatients() {
        return totalPatients;
    }
}