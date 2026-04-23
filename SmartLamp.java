public class SmartLamp extends SmartDevice implements Connectable {

    // Constructor
    public SmartLamp(String ipAddress) {
        super(ipAddress);
    }

    // Override method dari SmartDevice
    @Override
    public void turnOn() {
        System.out.println("Lampu menyala terang dengan IP " + ipAddress);
    }

    // Implementasi dari Connectable
    @Override
    public void connectWifi() {
        System.out.println("Lampu terhubung ke WiFi rumah.");
    }
}