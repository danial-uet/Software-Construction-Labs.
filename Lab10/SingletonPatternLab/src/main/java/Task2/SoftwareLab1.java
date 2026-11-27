package Task2;

public class SoftwareLab1 {
    private final PrintSpooler spooler;

    // Obtains the shared PrintSpooler instance
    public SoftwareLab1() {
        this.spooler = PrintSpooler.getInstance();
    }

    // Submits a print job from SoftwareLab1
    public void submitJob(String documentName) {
        spooler.addPrintJob("SoftwareLab1", documentName);
    }
}