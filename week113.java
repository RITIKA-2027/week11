package weekproject11;
interface Bike {
    void offer(); 
    default void details() {
        System.out.println("Bike details: Brand = Yamaha, Model = R15");
    }
}
interface Scooty {
    void offer(); 
    default void details() {
        System.out.println("Scooty details: Brand = Honda, Model = Activa");
    }
}
class BuySomething implements Bike, Scooty {
    public void offer() {
        System.out.println("Special Offers: 10% discount on both Bike and Scooty!");
    }
    public void details() {
        System.out.println("---- Bike Details ----");
        Bike.super.details();   
        System.out.println("---- Scooty Details ----");
        Scooty.super.details();   
    }
}
public class week113 {
    public static void main(String[] args) {
        BuySomething buy = new BuySomething();
        buy.offer();
        System.out.println();
        buy.details();
    }
}


 
