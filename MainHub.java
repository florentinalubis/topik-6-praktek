public class MainHub {
    public static void main(String[] args) {

        // Upcasting
        SmartDevice device = new SmartLamp("192.168.1.20");

        // Panggil turnOn()
        device.turnOn();

        // Downcasting untuk akses connectWifi()
        if (device instanceof SmartLamp) {
            SmartLamp lamp = (SmartLamp) device;
            lamp.connectWifi();
        }
    }
}