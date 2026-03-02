package Session15.Bai05;
import java.util.Stack;
public class EmergencyCase {
    private Patient patient;
    private Stack<TreatmentStep> steps;
    public EmergencyCase(Patient patient) {
        this.patient = patient;
        steps = new Stack<>();
    }
    public void addStep(TreatmentStep step) {
        steps.push(step);
        System.out.println("Da them buoc xu ly:");
        System.out.println(step);
    }
    public TreatmentStep undoStep() {
        if (steps.isEmpty()) {
            System.out.println("Khong co buoc nao de Undo!");
            return null;
        }
        TreatmentStep removed = steps.pop();
        System.out.println("Da Undo buoc:");
        System.out.println(removed);
        return removed;
    }
    public void displaySteps() {
        System.out.println("Cac buoc xu ly");
        if (steps.isEmpty()) {
            System.out.println("Chua co buoc nao.");
        } else {
            for (int i = steps.size() - 1; i >= 0; i--) {
                System.out.println(steps.get(i));
            }
        }
    }
    public Patient getPatient() {
        return patient;
    }
}