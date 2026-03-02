package Session15.Bai01;
import java.util.Stack;
public class MedicalRecordHistory {
    private Stack<EditAction> history;
    public MedicalRecordHistory() {
        history = new Stack<>();
    }
    public void addEdit(EditAction action) {
        history.push(action);
        System.out.println("Da them chinh sua:");
        System.out.println(action);
        displayHistory();
    }
    public EditAction undoEdit() {
        if (isEmpty()) {
            System.out.println("Khong co chinh sua nao de Undo!");
            return null;
        }
        EditAction removed = history.pop();
        System.out.println("Da Undo:");
        System.out.println(removed);
        displayHistory();
        return removed;
    }
    public EditAction getLatestEdit() {
        if (isEmpty()) {
            System.out.println("Stack rong!");
            return null;
        }
        return history.peek();
    }
    public boolean isEmpty() {
        return history.isEmpty();
    }
    public void displayHistory() {
        System.out.println("Lich su chinh sua");
        if (history.isEmpty()) {
            System.out.println("Khong co chinh sua nao.");
        } else {
            for (int i = history.size() - 1; i >= 0; i--) {
                System.out.println(history.get(i));
            }
        }
    }
}