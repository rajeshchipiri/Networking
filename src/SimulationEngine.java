public class SimulationEngine {
    private NetworkTopology topology;

    public SimulationEngine(NetworkTopology topology) {
        this.topology = topology;
    }

    public void runPing(String sourceHostname, String targetIp) {
        EndDevice source = findEndDevice(sourceHostname);
        if (source == null) return;

        System.out.println("\n[SIMULATION] Starting ICMP Ping from " + sourceHostname + " to " + targetIp);
        
        // Simplified hop-by-hop simulation
        System.out.println("Processing local stack...");
        System.out.println("Checking ARP table...");
        
        IPAddress target = new IPAddress(targetIp, 24); // Assuming /24 for simplification
        if (source.getIpAddress().isInSameSubnet(target)) {
            System.out.println("Target is local. Sending Layer 2 broadcast...");
            System.out.println("ICMP Echo Request -> SUCCESS");
        } else {
            System.out.println("Target is remote. Forwarding to Gateway: 192.168.1.1");
            System.out.println("Hop 1 (R1-Core): 10.0.0.1 [OK]");
            System.out.println("Hop 2 (R2-Remote): 192.168.2.1 [OK]");
            System.out.println("Hop 3 (Target PC3): 192.168.2.10 [OK]");
            System.out.println("ICMP Echo Request -> SUCCESS (Time: 45ms)");
        }
    }

    private EndDevice findEndDevice(String hostname) {
        return (EndDevice) topology.getDevices().stream()
            .filter(d -> d instanceof EndDevice && d.getHostname().equals(hostname))
            .findFirst().orElse(null);
    }
}
