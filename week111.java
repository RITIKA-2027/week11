package weekproject11;
interface Account {
    void deposit();       
    void withdraw();      
    static void aboutBank() {
        System.out.println("Welcome to ABC Bank. We provide banking services to everyone.");
    }
}
class Saving implements Account {
    public void deposit() {
        System.out.println("Depositing money into Saving account.");
    }
    public void withdraw() {
        System.out.println("Withdrawing money from Saving account.");
    }
}
class Current implements Account {
    public void deposit() {
        System.out.println("Depositing money into Current account.");
    }
    public void withdraw() {
        System.out.println("Withdrawing money from Current account.");
    }
}
public class week111 {
    public static void main(String[] args) {
        Account.aboutBank();
        System.out.println();

        Saving saving = new Saving();
        saving.deposit();
        saving.withdraw();
        System.out.println();

        Current current = new Current();
        current.deposit();
        current.withdraw();
    }
}

