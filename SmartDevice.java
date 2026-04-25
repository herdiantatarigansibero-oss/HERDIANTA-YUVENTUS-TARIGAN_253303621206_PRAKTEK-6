public abstract class SmartDevice {
    protected String ipAddress;

    // Constructor
    public SmartDevice(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    // Abstract method (wajib diimplementasikan subclass)
    public abstract void turnOn();
}