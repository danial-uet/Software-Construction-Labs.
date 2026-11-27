package Task3;

public class RefactoredAuditLogger {
    // volatile ensures visibility across threads and prevents instruction reordering
    private static volatile RefactoredAuditLogger instance;

    // Private constructor blocks external instantiation
    private RefactoredAuditLogger() {
    }

    // Double-Checked Locking avoids synchronization overhead after initialization
    public static RefactoredAuditLogger getInstance() {
        if (instance == null) {
            synchronized (RefactoredAuditLogger.class) {
                if (instance == null) {
                    try {
                        Thread.sleep(50);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                    instance = new RefactoredAuditLogger();
                }
            }
        }
        return instance;
    }
}