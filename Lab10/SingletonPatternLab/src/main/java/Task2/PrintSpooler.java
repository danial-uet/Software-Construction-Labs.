package Task2;

import java.util.LinkedList;
import java.util.Queue;

public class PrintSpooler {
    // Single Singleton instance
    private static PrintSpooler instance;
    // Encapsulated FIFO queue of pending print jobs
    private final Queue<String> jobQueue;

    // Private constructor prevents external instantiation
    private PrintSpooler() {
        this.jobQueue = new LinkedList<>();
    }

    // Global access point
    public static synchronized PrintSpooler getInstance() {
        if (instance == null) {
            instance = new PrintSpooler();
        }
        return instance;
    }

    // Adds a print job with lab and document details
    public synchronized void addPrintJob(String labName, String documentName) {
        String job = labName + ": " + documentName;
        jobQueue.add(job);
        System.out.println("Queued [" + job + "] | Pending jobs: " + jobQueue.size());
    }

    // Processes and removes the next print job in FIFO order
    public synchronized String processNextJob() {
        String job = jobQueue.poll();
        if (job != null) {
            System.out.println("Processing [" + job + "] | Pending jobs: " + jobQueue.size());
        } else {
            System.out.println("No pending print jobs.");
        }
        return job;
    }

    // Returns the number of pending print jobs
    public synchronized int getPendingJobCount() {
        return jobQueue.size();
    }
}