package network;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;

public class SocketInfo {

    private static final int PORT = 80;
    private static final int TIMEOUT_MS = 5000;

    private static final String[] HOSTS = {
            "www.wp.pl",
            "www.ug.gda.pl",
            "www.onet.pl",
            "www.interia.pl"
    };

    public void printSocketInfoForAllHosts() {
        for (String host : HOSTS) {
            printSocketInfo(host);
        }
    }

    public void printSocketInfo(String host) {
        try (Socket socket = new Socket()) {
            socket.connect(new InetSocketAddress(host, PORT), TIMEOUT_MS);

            String remoteAddress = socket.getInetAddress().getHostAddress();
            int remotePort = socket.getPort();
            int localPort = socket.getLocalPort();

            System.out.println("--- " + host + " ---");
            System.out.println("  Zdalny adres IP:    " + remoteAddress);
            System.out.println("  Zdalny port:        " + remotePort);
            System.out.println("  Lokalny port:       " + localPort);
            System.out.println();

        } catch (IOException e) {
            System.err.println("Błąd: " + host + " - " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SocketInfo info = new SocketInfo();
        info.printSocketInfoForAllHosts();
    }
}
