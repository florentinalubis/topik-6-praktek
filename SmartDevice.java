public abstract class SmartDevice {
    protected String ipAddress;

    // Constructor
    public SmartDevice(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    // Abstract method
    public abstract void turnOn();
}