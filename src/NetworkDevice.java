import java.util.ArrayList;
import java.util.List;

public abstract class NetworkDevice {
    private String hostname;
    private String macAddress;
    protected List<NetworkDevice> connectedDevices = new ArrayList<>();

    public NetworkDevice(String hostname, String macAddress) {
        this.hostname = hostname;
        this.macAddress = macAddress;
    }

    public String getHostname() { return hostname; }
    public String getMacAddress() { return macAddress; }

    public void connect(NetworkDevice other) {
        if (!connectedDevices.contains(other)) {
            connectedDevices.add(other);
            other.connectedDevices.add(this);
        }
    }

    public abstract void processPacket(String sourceIp, String destIp, String data);
}
