package Session15.Bai02;
public class Main {
    public static void main(String[] args) {
        PatientQueue queue = new PatientQueue();
        queue.addPatient(new Patient("BN01", "Nguyen Van A", 25));
        queue.addPatient(new Patient("BN02", "Tran Thi B", 30));
        queue.addPatient(new Patient("BN03", "Le Van C", 40));
        System.out.println("Benh nhan tiep theo se duoc kham:");
        System.out.println(queue.peekNextPatient());
        queue.callNextPatient();
        queue.callNextPatient();
    }
}