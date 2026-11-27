package Task2;

public class NetworkingLab2 {
    private final PrintSpooler spooler;

    // Obtains the shared PrintSpooler instance
    public NetworkingLab2() {
        this.spooler = PrintSpooler.getInstance();
    }

    // Submits a print job from NetworkingLab2
    public void submitJob(String documentName) {
        spooler.addPrintJob("NetworkingLab2", documentName);
    }
}