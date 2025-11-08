package weekproject11;
interface Device {
    void powerOn();
}
interface SmartDevice extends Device {
    void connectWiFi();  
}
class SmartPhone implements SmartDevice {
    public void powerOn() {
        System.out.println("SmartPhone is powered on.");
    }
    public void connectWiFi() {
        System.out.println("SmartPhone is connected to WiFi.");
    }
}
public class week115 {
    public static void main(String[] args) {
        SmartPhone phone = new SmartPhone();
        phone.powerOn();      
        phone.connectWiFi();   
    }
}
