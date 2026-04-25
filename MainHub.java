public class MainHub {
    public static void main(String[] args) {

        // Upcasting: objek SmartLamp disimpan dalam tipe SmartDevice
        SmartDevice device = new SmartLamp("192.168.1.10");

        // Memanggil method dari abstract class
        device.turnOn();

        // Downcasting: mengubah kembali ke SmartLamp agar bisa akses connectWifi()
        // Tujuan: karena method connectWifi() tidak ada di SmartDevice
        SmartLamp lamp = (SmartLamp) device;

        lamp.connectWifi();
    }
}