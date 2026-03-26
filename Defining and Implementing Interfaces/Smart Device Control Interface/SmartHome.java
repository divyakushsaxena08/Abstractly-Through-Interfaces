public class SmartHome {
    public static void main(String[] args) {
        SmartDevice device;

        device = new Light();
        device.turnOn();
        device.turnOff();

        device = new AC();
        device.turnOn();
        device.turnOff();

        device = new TV();
        device.turnOn();
        device.turnOff();
    }
}