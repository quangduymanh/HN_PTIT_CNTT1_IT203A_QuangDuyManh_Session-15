package Session15.Bai03;
public class Main {
    public static void main(String[] args) {
        MedicationProcessChecker checker = new MedicationProcessChecker();
        String[] actions1 = {"PUSH", "PUSH", "POP", "POP"};
        System.out.println("Kiem tra quy trinh 1:");
        checker.checkProcess(actions1);
        System.out.println();
        String[] actions2 = {"POP", "PUSH"};
        System.out.println("Kiem tra quy trinh 2:");
        checker.checkProcess(actions2);
        System.out.println();
        String[] actions3 = {"PUSH", "PUSH", "POP"};
        System.out.println("Kiem tra quy trinh 3:");
        checker.checkProcess(actions3);
    }
}