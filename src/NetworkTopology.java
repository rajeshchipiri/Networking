import java.util.*;

public class NetworkTopology {
    private List<NetworkDevice> devices = new ArrayList<>();

    public void addDevice(NetworkDevice device) {
        devices.add(device);
    }

    public void buildDefaultLAN() {
        // Router 1
        Router r1 = new Router("R1-Core", "00:11:22:33:44:55");
        r1.addInterface("Gi0/0", new IPAddress("192.168.1.1", 24));
        r1.addInterface("Gi0/1", new IPAddress("10.0.0.1", 30));

        // Router 2
        Router r2 = new Router("R2-Remote", "AA:BB:CC:DD:EE:FF");
        r2.addInterface("Gi0/0", new IPAddress("192.168.2.1", 24));
        r2.addInterface("Gi0/1", new IPAddress("10.0.0.2", 30));

        // Connections
        r1.connect(r2);

        // Switches
        Switch sw1 = new Switch("SW1-LAN_A", "11:11:11:11:11:11");
        Switch sw2 = new Switch("SW2-LAN_B", "22:22:22:22:22:22");

        r1.connect(sw1);
        r2.connect(sw2);

        // End Devices
        EndDevice pc1 = new EndDevice("PC1", "D1:D1:D1:D1:D1:D1", new IPAddress("192.168.1.10", 24), new IPAddress("192.168.1.1", 24));
        EndDevice pc2 = new EndDevice("PC2", "D2:D2:D2:D2:D2:D2", new IPAddress("192.168.1.11", 24), new IPAddress("192.168.1.1", 24));
        EndDevice pc3 = new EndDevice("PC3", "D3:D3:D3:D3:D3:D3", new IPAddress("192.168.2.10", 24), new IPAddress("192.168.2.1", 24));

        sw1.connect(pc1);
        sw1.connect(pc2);
        sw2.connect(pc3);

        devices.addAll(Arrays.asList(r1, r2, sw1, sw2, pc1, pc2, pc3));
    }

    public List<NetworkDevice> getDevices() { return devices; }
}
