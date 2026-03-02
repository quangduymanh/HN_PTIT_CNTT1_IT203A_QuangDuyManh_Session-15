package Session15.Bai05;
public class Main {
    public static void main(String[] args) {
        EmergencyCaseQueue queue = new EmergencyCaseQueue();
        EmergencyCase case1 = new EmergencyCase(
                new Patient("BN01", "Nguyen Van A", 30));
        EmergencyCase case2 = new EmergencyCase(
                new Patient("BN02", "Tran Thi B", 45));
        queue.addCase(case1);
        queue.addCase(case2);
        System.out.println("\n--- Bat dau xu ly ---\n");
        EmergencyCase current = queue.getNextCase();
        if (current != null) {
            current.addStep(new TreatmentStep("Tiep nhan", "09:00"));
            current.addStep(new TreatmentStep("Chan doan", "09:10"));
            current.addStep(new TreatmentStep("Dieu tri", "09:20"));
            current.displaySteps();
            current.undoStep();
            current.displaySteps();
        }
    }
}