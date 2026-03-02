package Session15.Bai03;
import java.util.Stack;
public class MedicationProcessChecker {
    private Stack<String> stack;
    public MedicationProcessChecker() {
        stack = new Stack<>();
    }
    public boolean checkProcess(String[] actions) {
        reset();
        for (int i = 0; i < actions.length; i++) {
            String action = actions[i];

            if (action.equalsIgnoreCase("PUSH")) {
                stack.push("Medication");
                System.out.println("Buoc " + (i + 1) + ": PUSH -> Phat thuoc");
            }
            else if (action.equalsIgnoreCase("POP")) {
                if (stack.isEmpty()) {
                    System.out.println("Loi tai buoc " + (i + 1) + ": POP khi Stack dang rong!");
                    return false;
                }
                stack.pop();
                System.out.println("Buoc " + (i + 1) + ": POP -> Hoan tat phat thuoc");
            }
            else {
                System.out.println("Loi tai buoc " + (i + 1) + ": Hanh dong khong hop le!");
                return false;
            }
        }
        if (!stack.isEmpty()) {
            System.out.println("Loi: Ket thuc ca truc nhung van con thuoc chua hoan tat!");
            return false;
        }
        System.out.println("Quy trinh hop le. Ca truc hoan tat dung quy dinh.");
        return true;
    }
    public void reset() {
        stack.clear();
    }
}