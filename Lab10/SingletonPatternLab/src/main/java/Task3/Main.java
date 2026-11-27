package Task3;

public class Main {
    private static final int THREAD_COUNT = 5;

    public static void main(String[] args) throws InterruptedException {
        System.out.println("--- Naive AuditLogger (Race Condition) ---");
        runNaiveAuditLogger();

        System.out.println("--- RefactoredAuditLogger (Double-Checked Locking) ---");
        runRefactoredAuditLogger();
    }

    private static void runNaiveAuditLogger() throws InterruptedException {
        Thread[] threads = new Thread[THREAD_COUNT];
        for (int i = 0; i < THREAD_COUNT; i++) {
            threads[i] = new Thread(() -> {
                AuditLogger logger = AuditLogger.getInstance();
                System.out.println(Thread.currentThread().getName() + " HashCode: "
                        + System.identityHashCode(logger));
            }, "Naive-Thread-" + (i + 1));
            threads[i].start();
        }
        for (Thread thread : threads) {
            thread.join();
        }
    }

    private static void runRefactoredAuditLogger() throws InterruptedException {
        Thread[] threads = new Thread[THREAD_COUNT];
        for (int i = 0; i < THREAD_COUNT; i++) {
            threads[i] = new Thread(() -> {
                RefactoredAuditLogger logger = RefactoredAuditLogger.getInstance();
                System.out.println(Thread.currentThread().getName() + " HashCode: "
                        + System.identityHashCode(logger));
            }, "Safe-Thread-" + (i + 1));
            threads[i].start();
        }
        for (Thread thread : threads) {
            thread.join();
        }
    }
}