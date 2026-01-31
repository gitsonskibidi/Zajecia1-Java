package network;

import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;

public class NetworkInterfaceInfo {

    public void printAddressesForInterface(String interfaceName) {
        if (interfaceName == null || interfaceName.isBlank()) {
            printAvailableInterfaces();
            return;
        }

        try {
            NetworkInterface netIf = NetworkInterface.getByName(interfaceName);

            if (netIf == null) {
                System.err.println("Interfejs nie znaleziony: " + interfaceName);
                printAvailableInterfaces();
                return;
            }

            System.out.println("Interfejs: " + netIf.getName() + " (" + netIf.getDisplayName() + ")");
            System.out.println("Adresy IP:");

            Enumeration<InetAddress> addresses = netIf.getInetAddresses();
            boolean hasAny = false;

            while (addresses.hasMoreElements()) {
                InetAddress addr = addresses.nextElement();
                System.out.println("  - " + addr.getHostAddress());
                hasAny = true;
            }

            if (!hasAny) {
                System.out.println("  (brak adresów)");
            }

        } catch (SocketException e) {
            System.err.println("Błąd: " + e.getMessage());
        }
    }

    private void printAvailableInterfaces() {
        try {
            System.out.println("Dostępne interfejsy sieciowe:");
            Enumeration<NetworkInterface> interfaces = NetworkInterface.getNetworkInterfaces();
            while (interfaces.hasMoreElements()) {
                NetworkInterface ni = interfaces.nextElement();
                System.out.println("  " + ni.getName() + " - " + ni.getDisplayName());
            }
        } catch (SocketException e) {
            System.err.println("Błąd: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        NetworkInterfaceInfo info = new NetworkInterfaceInfo();
        String interfaceName = args.length > 0 ? args[0] : null;
        info.printAddressesForInterface(interfaceName);
    }
}
