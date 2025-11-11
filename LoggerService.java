/*
Q1. Implement the Singleton Pattern to create a thread-safe LoggerService class.
   - The class should have a private constructor.
   - A public static method should return the single instance.

👉 Description:
   The Singleton pattern ensures only one instance of a class exists globally.
   We use double-checked locking to make it thread-safe while minimizing synchronization cost.
*/

public final class LoggerService {
    // Volatile ensures visibility of instance updates across threads.
    private static volatile LoggerService instance;

    // Private constructor prevents instantiation from other classes.
    private LoggerService() { }

    // Public accessor method with thread-safe double-checked locking.
    public static LoggerService getInstance() {
        if (instance == null) { // First check (no locking)
            synchronized (LoggerService.class) {
                if (instance == null) { // Second check (with locking)
                    instance = new LoggerService();
                }
            }
        }
        return instance;
    }

    public void log(String message) {
        System.out.println("[" + Thread.currentThread().getName() + "] " + message);
    }

    public static void main(String[] args) {
        LoggerService logger = LoggerService.getInstance();
        logger.log("Singleton pattern working!");
    }
}
