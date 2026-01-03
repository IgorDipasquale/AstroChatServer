package serverHTTPS;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;

import network.Wifi;
import serverHTTPS.util.FileUtil;

public class ServerHTTP {
	private static final int port = 6766;
	private static ServerSocket serverSocket;
	private static BufferedWriter wr;
	private static BufferedReader br;
	private static List<ClientHandler> listClient = new ArrayList<>();
	
	
	
	
	
	
	public static void main(String args[]) throws IOException {
		 String wifi = Wifi.getWifiIP();
		 
		 FileUtil.write(wifi + "www.astrochat.com", "C:\\Windows\\System32\\drivers\\etc\\hosts");
		
		serverSocket = new ServerSocket(port);
		while(true) {
			 System.out.println("Connessione del server ip "+ serverSocket.getInetAddress().getHostAddress()+" sulla porta "+port);
			 Socket clientSocket = serverSocket.accept();
			 
			 listClient.add(new ClientHandler(clientSocket,listClient.size()));
		}
		 
		 
	}

}
