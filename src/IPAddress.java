public class IPAddress {
    private final String address;
    private final int prefixLength;

    public IPAddress(String address, int prefixLength) {
        this.address = address;
        this.prefixLength = prefixLength;
    }

    public String getAddress() {
        return address;
    }

    public int getPrefixLength() {
        return prefixLength;
    }

    public boolean isInSameSubnet(IPAddress other) {
        if (this.prefixLength != other.prefixLength) return false;
        long mask = (0xFFFFFFFFL << (32 - prefixLength)) & 0xFFFFFFFFL;
        return (ipToLong(this.address) & mask) == (ipToLong(other.address) & mask);
    }

    private static long ipToLong(String ipAddress) {
        String[] octets = ipAddress.split("\\.");
        long result = 0;
        for (int i = 0; i < 4; i++) {
            result |= (Long.parseLong(octets[i]) << (24 - (8 * i)));
        }
        return result;
    }

    @Override
    public String toString() {
        return address + "/" + prefixLength;
    }
}
