package Task1;

public class DatabaseConnectionManager {
    // Single lazy-initialized instance
    private static DatabaseConnectionManager instance;
    // Tracks constructor executions
    private static int constructorCount = 0;

    // Private constructor blocks external instantiation
    private DatabaseConnectionManager() {
        constructorCount++;
    }

    // Global lazy access point
    public static DatabaseConnectionManager getInstance() {
        if (instance == null) {
            instance = new DatabaseConnectionManager();
        }
        return instance;
    }

    // Executes a sample SQL query for a module
    public void executeQuery(String moduleName, String sql) {
        System.out.println("[" + moduleName + "] Executing: " + sql);
    }

    // Returns total constructor executions
    public static int getConstructorCount() {
        return constructorCount;
    }
}