public class EndDevice extends NetworkDevice {
    private IPAddress ipAddress;
    private IPAddress gateway;

    public EndDevice(String hostname, String macAddress, IPAddress ipAddress, IPAddress gateway) {
        super(hostname, macAddress);
        this.ipAddress = ipAddress;
        this.gateway = gateway;
    }

    public IPAddress getIpAddress() { return ipAddress; }

    @Override
    public void processPacket(String sourceIp, String destIp, String data) {
        if (destIp.equals(ipAddress.getAddress())) {
            System.out.println("[" + getHostname() + "] Received packet from " + sourceIp + ": " + data);
        }
    }

    public void sendPing(String targetIp) {
        System.out.println("[" + getHostname() + "] Pinging " + targetIp + "...");
        // Simulation logic: Find path in topology
    }
}
