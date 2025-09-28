// Target class: USB-C Charger
class UsbCCharger {
    private final int voltage;

    public UsbCCharger(int voltage) {
        this.voltage = voltage;
    }

    public int getVoltage() {
        return voltage;
    }

    public boolean charge(DeviceUsbC device) {
        return this.voltage >= device.getRequiredVoltage();
    }
}

// Target interface: Devices with USB-C port
class DeviceUsbC {
    private final int requiredVoltage;

    public DeviceUsbC(int requiredVoltage) {
        this.requiredVoltage = requiredVoltage;
    }

    public int getRequiredVoltage() {
        return requiredVoltage;
    }
}

// Incompatible class: Old iPhone with Lightning port
class DeviceLightning {
    private final int powerNeed;

    public DeviceLightning(int powerNeed) {
        this.powerNeed = powerNeed;
    }

    public int getPowerNeed() {
        return powerNeed;
    }
}

// Adapter: Lightning-to-USB-C adapter
class LightningToUsbCAdapter extends DeviceUsbC {
    private final DeviceLightning lightningDevice;

    public LightningToUsbCAdapter(DeviceLightning lightningDevice) {
        super(lightningDevice.getPowerNeed());
        this.lightningDevice = lightningDevice;
    }

    @Override
    public int getRequiredVoltage() {
        return lightningDevice.getPowerNeed();
    }
}

// Client code
public class Main {
    public static void main(String[] args) {
        UsbCCharger charger = new UsbCCharger(20);

        DeviceUsbC laptop = new DeviceUsbC(18);
        System.out.println("Laptop charging: " + charger.charge(laptop)); // true

        DeviceLightning oldIphone = new DeviceLightning(15);
        DeviceLightning bigIPad = new DeviceLightning(25);


        LightningToUsbCAdapter iphoneAdapter = new LightningToUsbCAdapter(oldIphone);
        LightningToUsbCAdapter ipadAdapter = new LightningToUsbCAdapter(bigIPad);

        System.out.println("Old iPhone charging: " + charger.charge(iphoneAdapter)); // true
        System.out.println("Big iPad charging: " + charger.charge(ipadAdapter));     // false
    }
}
