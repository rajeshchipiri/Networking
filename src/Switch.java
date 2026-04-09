public class Switch extends NetworkDevice {
    public Switch(String hostname, String macAddress) {
        super(hostname, macAddress);
    }

    @Override
    public void processPacket(String sourceIp, String destIp, String data) {
        System.out.println("[" + getHostname() + "] Switching frame for destination IP: " + destIp);
        // L2 switching logic (broadcast if MAC unknown, but here simplified to IP matching)
        for (NetworkDevice device : connectedDevices) {
            device.processPacket(sourceIp, destIp, data);
        }
    }
}
