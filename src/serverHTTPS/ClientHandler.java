package serverHTTPS;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.Socket;

import serverHTTPS.model.HTTPRequest;
import serverHTTPS.model.HTTPResponse;

public class ClientHandler extends Thread{
	
	private Socket socket;
	private int nSocket;
	public ClientHandler(Socket socket, int nSocket) {
		this.socket = socket;
		this.nSocket = nSocket;
		this.start();
	}
	
	public void run() {
	    try {
	        InputStream in = socket.getInputStream();
	        OutputStream out = socket.getOutputStream();

	        
	        ByteArrayOutputStream headerBuffer = new ByteArrayOutputStream();
	        int prev = 0, curr;
	        while ((curr = in.read()) != -1) {
	            headerBuffer.write(curr);
	            if (prev == '\r' && curr == '\n') {
	                byte[] h = headerBuffer.toByteArray();
	                int len = h.length;
	                if (len >= 4 &&
	                    h[len - 4] == '\r' &&
	                    h[len - 3] == '\n' &&
	                    h[len - 2] == '\r' &&
	                    h[len - 1] == '\n') {
	                    break;
	                }
	            }
	            prev = curr;
	        }

	        String headerString = headerBuffer.toString("ISO-8859-1");

	        
	        HTTPRequest httpRequest = new HTTPRequest(new StringBuilder(headerString));
	        
	        System.out.println(httpRequest);

	       
	        int contentLength = Integer.parseInt(
	            httpRequest.getHeaders().getOrDefault("Content-Length", "0")
	        );

	        if (contentLength > 0) {
	            byte[] body = in.readNBytes(contentLength);
	            httpRequest.setBody(body);
	        }

	       
	       

	       
	        HTTPResponse httpResponse = new HTTPResponse(httpRequest);
	        httpResponse.send(out);

	        out.flush();
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	}

	    
	
}
