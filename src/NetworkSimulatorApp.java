public class NetworkSimulatorApp {
    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("   Basic Network Design - Cisco Simulator  ");
        System.out.println("==========================================\n");

        NetworkTopology topology = new NetworkTopology();
        topology.buildDefaultLAN();

        System.out.println("Topology built successfully with " + topology.getDevices().size() + " devices.");

        SimulationEngine engine = new SimulationEngine(topology);
        
        // Success case: PC1 to PC2 (Local)
        engine.runPing("PC1", "192.168.1.11");

        // Success case: PC1 to PC3 (Remote)
        engine.runPing("PC1", "192.168.2.10");
        
        // Troubleshooting case
        EndDevice pc1 = (EndDevice) topology.getDevices().stream()
                .filter(d -> d.getHostname().equals("PC1"))
                .findFirst().get();
        TroubleshootingEngine.diagnose(pc1, "192.168.2.10", topology);
    }
}
