package Task2;

public class Main {
    public static void main(String[] args) {
        SoftwareLab1 lab1 = new SoftwareLab1();
        NetworkingLab2 lab2 = new NetworkingLab2();

        // Two jobs from SoftwareLab1 and one job from NetworkingLab2
        lab1.submitJob("OOP_Assignment.pdf");
        lab1.submitJob("UML_Diagrams.png");
        lab2.submitJob("Subnet_Topology.docx");

        // Shared queue verification and sequential FIFO processing
        PrintSpooler sharedSpooler = PrintSpooler.getInstance();
        System.out.println("Same instance: " + (PrintSpooler.getInstance() == sharedSpooler));
        System.out.println("Total pending jobs before processing: " + sharedSpooler.getPendingJobCount());

        while (sharedSpooler.getPendingJobCount() > 0) {
            sharedSpooler.processNextJob();
        }

        System.out.println("Remaining pending jobs: " + sharedSpooler.getPendingJobCount());
    }
}