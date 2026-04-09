import java.util.HashMap;
import java.util.Map;

public class Router extends NetworkDevice {
    private Map<String, IPAddress> interfaces = new HashMap<>();
    private Map<String, String> routingTable = new HashMap<>(); // Network -> NextHop

    public Router(String hostname, String macAddress) {
        super(hostname, macAddress);
    }

    public void addInterface(String name, IPAddress ip) {
        interfaces.put(name, ip);
    }

    public void addRoute(String network, String nextHop) {
        routingTable.put(network, nextHop);
    }

    @Override
    public void processPacket(String sourceIp, String destIp, String data) {
        System.out.println("[" + getHostname() + "] Routing packet to " + destIp);
        // Routing logic simulation
    }
}
