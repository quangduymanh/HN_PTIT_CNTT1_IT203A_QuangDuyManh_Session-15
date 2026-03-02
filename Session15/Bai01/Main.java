package Session15.Bai01;
public class Main {
    public static void main(String[] args) {
        MedicalRecordHistory history = new MedicalRecordHistory();
        history.addEdit(new EditAction("Cap nhat nhiet do 38.5C", "02/03/2026 09:00"));
        history.addEdit(new EditAction("Them ket qua xet nghiem mau", "02/03/2026 09:30"));
        history.addEdit(new EditAction("Chinh sua chan doan", "02/03/2026 10:00"));
        System.out.println("Chinh sua gan nhat:");
        System.out.println(history.getLatestEdit());
        history.undoEdit();
        history.undoEdit();
    }
}