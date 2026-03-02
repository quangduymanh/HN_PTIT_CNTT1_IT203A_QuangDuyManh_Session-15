package Session15.Bai06;
public class Main {
    public static void main(String[] args) {
        System.out.println("BENH NHAN CHO KHAM");
        PatientWaitingQueue waitingQueue = new PatientWaitingQueue();
        waitingQueue.addPatient(new Patient("BN01", "Nguyen Van A", 30, "Nam"));
        waitingQueue.addPatient(new Patient("BN02", "Tran Thi B", 25, "Nu"));
        System.out.println("So benh nhan dang cho: " + waitingQueue.getTotalPatients());
        System.out.println("Goi kham: " + waitingQueue.callNextPatient());
        System.out.println();
        System.out.println("LICH SU CHINH SUA");
        MedicalRecordHistory history = new MedicalRecordHistory("HS01");
        history.addEdit(new EditAction("Cap nhat chan doan", "BS A", "09:00"));
        history.addEdit(new EditAction("Them ket qua xet nghiem", "BS B", "09:30"));
        System.out.println("Undo: " + history.undoEdit());
        System.out.println();
        System.out.println("HE THONG GOI SO");
        TicketSystem ticketSystem = new TicketSystem();
        ticketSystem.issueTicket("08:00");
        ticketSystem.issueTicket("08:05");
        System.out.println("Dang goi so: " + ticketSystem.callNext());
        System.out.println();
        System.out.println("UNDO NHAP LIEU");
        UndoManager undoManager = new UndoManager(5);
        undoManager.addAction(new InputAction("Ten", "A", "B", "10:00"));
        undoManager.addAction(new InputAction("Tuoi", "30", "31", "10:05"));
        System.out.println("Hoan tac: " + undoManager.undo());
    }
}