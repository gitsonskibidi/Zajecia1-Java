package network;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class PortScanner {

    private static final int CONNECT_TIMEOUT_MS = 200;
    private static final int MIN_PORT = 0;
    private static final int MAX_PORT = 65535;

    public List<Integer> scan(String host, int fromPort, int toPort) {
        List<Integer> openPorts = new ArrayList<>();

        if (host == null || host.isBlank()) {
            System.err.println("Błąd: Brak adresu serwera");
            return openPorts;
        }

        fromPort = Math.max(MIN_PORT, Math.min(fromPort, MAX_PORT));
        toPort = Math.max(MIN_PORT, Math.min(toPort, MAX_PORT));
        if (fromPort > toPort) {
            int t = fromPort;
            fromPort = toPort;
            toPort = t;
        }

        System.out.println("Skanowanie " + host + " (porty " + fromPort + " - " + toPort + ")...");

        for (int port = fromPort; port <= toPort; port++) {
            try (Socket socket = new Socket()) {
                socket.connect(new InetSocketAddress(host, port), CONNECT_TIMEOUT_MS);
                openPorts.add(port);
                System.out.println("  [OTWARTY] port " + port);
            } catch (IOException e) {
            }
        }

        return openPorts;
    }

    /**
     * Skanuje pełny zakres portów 0–65535.
     */
    public List<Integer> scan(String host) {
        return scan(host, MIN_PORT, MAX_PORT);
    }

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Użycie: java network.PortScanner <adres_serwera> [max_port]");
            return;
        }

        String host = args[0];
        int maxPort = MAX_PORT;
        if (args.length > 1) {
            try {
                maxPort = Integer.parseInt(args[1]);
                maxPort = Math.max(MIN_PORT, Math.min(maxPort, MAX_PORT));
            } catch (NumberFormatException e) {
                System.err.println("Błąd: Nieprawidłowy format portu");
            }
        }

        PortScanner scanner = new PortScanner();
        List<Integer> open = scanner.scan(host, MIN_PORT, maxPort);

        System.out.println("\nZnaleziono " + open.size() + " otwartych portów.");
    }
}
