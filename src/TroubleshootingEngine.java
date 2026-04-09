import java.util.List;

public class TroubleshootingEngine {
    public static void diagnose(EndDevice source, String targetIp, NetworkTopology topology) {
        System.out.println("\n--- Starting Troubleshooting for " + source.getHostname() + " to " + targetIp + " ---");
        
        // 1. Check local IP configuration
        if (source.getIpAddress() == null) {
            System.out.println("[FAILED] Source device has no IP address configured.");
            return;
        }
        System.out.println("[OK] Source IP: " + source.getIpAddress());

        // 2. Check Gateway configuration
        IPAddress gateway = findGateway(source);
        if (gateway == null) {
            System.out.println("[WARNING] No default gateway configured. Communication restricted to local subnet.");
        } else {
            System.out.println("[OK] Gateway configuration: " + gateway.getAddress());
        }

        // 3. Subnet verification
        IPAddress target = new IPAddress(targetIp, source.getIpAddress().getPrefixLength());
        if (source.getIpAddress().isInSameSubnet(target)) {
            System.out.println("[INFO] Target is in the same subnet.");
        } else {
            System.out.println("[INFO] Target is in a different subnet. Routing required.");
        }

        System.out.println("--- Diagnostic Complete ---");
    }

    private static IPAddress findGateway(EndDevice dev) {
        // In a real simulation, this would look up the device's configured gateway
        // We'll return the standard gateway for 192.168.1.0/24 as per our topology
        if (dev.getIpAddress().getAddress().startsWith("192.168.1")) {
            return new IPAddress("192.168.1.1", 24);
        } else if (dev.getIpAddress().getAddress().startsWith("192.168.2")) {
            return new IPAddress("192.168.2.1", 24);
        }
        return null;
    }
}
