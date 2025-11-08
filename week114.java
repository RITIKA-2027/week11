package weekproject11;
interface Printer {
    void connect(); 
    default void details() {
        System.out.println("Printer details: Brand = HP, Model = LaserJet");
    }
}
interface Scanner {
    void connect(); 
    default void details() {
        System.out.println("Scanner details: Brand = Canon, Model = ScanMate");
    }
}
class MultiFunctionMachine implements Printer, Scanner {
    public void connect() {
        System.out.println("Connecting MultiFunctionMachine to computer...");
    }
    public void details() {
        System.out.println("---- Printer Details ----");
        Printer.super.details();   
        System.out.println("---- Scanner Details ----");
        Scanner.super.details(); 
    }
}
public class week114 {
    public static void main(String[] args) {
        MultiFunctionMachine mfm = new MultiFunctionMachine();
        mfm.connect();
        System.out.println();
        mfm.details();
    }
}
