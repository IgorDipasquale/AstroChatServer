package network;




import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;

public class Wifi {
	
	public static String getWifiIP() {
        try {
            Enumeration<NetworkInterface> interfaces = NetworkInterface.getNetworkInterfaces();

            while (interfaces.hasMoreElements()) {
                NetworkInterface iface = interfaces.nextElement();

                // Salta interfacce spente o di loopback
                if (!iface.isUp() || iface.isLoopback()) {
                    continue;
                }

                // Controlla se il nome della scheda indica Wi-Fi
                String name = iface.getName().toLowerCase();
                if (name.contains("wlan") || name.contains("wifi") || name.contains("wl") || name.contains("wireless")) {

                    Enumeration<InetAddress> addresses = iface.getInetAddresses();
                    while (addresses.hasMoreElements()) {
                        InetAddress addr = addresses.nextElement();

                        // Solo IPv4
                        if (addr.getAddress().length==4) {
                            return addr.getHostAddress();
                        }
                    }
                }
            }
        } catch (SocketException e) {
            e.printStackTrace();
        }

        return null; // Nessun IP trovato
    }

}
