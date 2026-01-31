package network;

import java.net.InetAddress;
import java.net.UnknownHostException;

public class LocalHostInfo {

    public void printLocalHostInfo() {
        try {
            InetAddress localHost = InetAddress.getLocalHost();

            String hostName = localHost.getHostName();
            String hostAddress = localHost.getHostAddress();

            System.out.println("Nazwa komputera: " + hostName);
            System.out.println("Adres IP:        " + hostAddress);

            InetAddress[] allAddresses = InetAddress.getAllByName(hostName);
            if (allAddresses.length > 1) {
                System.out.println("Wszystkie adresy:");
                for (InetAddress addr : allAddresses) {
                    System.out.println("  - " + addr.getHostAddress());
                }
            }

        } catch (UnknownHostException e) {
            System.err.println("Błąd: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        LocalHostInfo info = new LocalHostInfo();
        info.printLocalHostInfo();
    }
}
