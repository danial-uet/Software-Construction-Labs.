package Task1;

public class Main {
    public static void main(String[] args) {
        // Three independent university modules requesting instances
        DatabaseConnectionManager studentPortal = DatabaseConnectionManager.getInstance();
        DatabaseConnectionManager feeBillingService = DatabaseConnectionManager.getInstance();
        DatabaseConnectionManager attendanceTracker = DatabaseConnectionManager.getInstance();

        // Print identity hash codes for all three references
        System.out.println("StudentPortal HashCode: " + System.identityHashCode(studentPortal));
        System.out.println("FeeBillingService HashCode: " + System.identityHashCode(feeBillingService));
        System.out.println("AttendanceTracker HashCode: " + System.identityHashCode(attendanceTracker));

        // Execute a sample query from each module
        studentPortal.executeQuery("StudentPortal", "SELECT * FROM students;");
        feeBillingService.executeQuery("FeeBillingService", "SELECT * FROM fee_challans;");
        attendanceTracker.executeQuery("AttendanceTracker", "SELECT * FROM attendance_records;");

        // Prove single instance using == and constructor count
        boolean isSingleInstance = (studentPortal == feeBillingService) && (feeBillingService == attendanceTracker);
        System.out.println("Single instance verified (==): " + isSingleInstance);
        System.out.println("Constructor executions: " + DatabaseConnectionManager.getConstructorCount());
    }
}