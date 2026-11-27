package Task3;

public class AuditLogger {
    // Shared instance without synchronization
    private static AuditLogger instance;

    // Private constructor blocks external instantiation
    private AuditLogger() {
    }

    // Naive lazy initialization with simulated latency before instantiation
    public static AuditLogger getInstance() {
        if (instance == null) {
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            instance = new AuditLogger();
        }
        return instance;
    }
}