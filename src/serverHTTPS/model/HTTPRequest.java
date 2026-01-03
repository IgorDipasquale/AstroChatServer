package serverHTTPS.model;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class HTTPRequest {
	private String method;
	private String path;
	private String httpVersion;
	private Map<String, String> headers;
	private byte[] body;

	public HTTPRequest(StringBuilder header) {
		headers = new HashMap<>();
		parse(header.toString());
	}
	
	public void setBody(byte[] body) {
		this.body = body;
	}
	
	public byte[] getBody() {
		return body;
	}

	private void parse(String header) {
		String lines[] = header.split("\r\n");
		if(lines.length == 0) return;
		
		String requestLine[] = lines[0].split(" ");
		
		if(requestLine.length != 3) return;
		
		this.method = requestLine[0];
		this.path = requestLine[1];
		this.httpVersion = requestLine[2];
		
		
		for(int i=1;i<lines.length;i++) {
			String line = lines[i];
			
			if(line.isEmpty()) break;
			
			int doubleDotIndex = line.indexOf(":");
			
			if(doubleDotIndex==-1) continue;
			
			String key= line.substring(0, doubleDotIndex).trim();
			String value = line.substring(doubleDotIndex+1).trim();
			
			
			this.headers.put(key, value);
			
			
		}
		
		
		
	}

	public String getMethod() {
		return method;
	}

	public void setMethod(String method) {
		this.method = method;
	}

	public String getPath() {
		return path;
	}

	public void setPath(String path) {
		this.path = path;
	}

	public String getHttpVersion() {
		return httpVersion;
	}

	public void setHttpVersion(String httpVersion) {
		this.httpVersion = httpVersion;
	}

	public Map<String, String> getHeaders() {
		return headers;
	}

	public void setHeaders(Map<String, String> headers) {
		this.headers = headers;
	}

	public boolean hasHeaders(String key) {
		if (key == null) return false;

        
        for (String headerKey : headers.keySet()) {
            if (headerKey.equalsIgnoreCase(key)) {
                return true;
            }
        }
        return false;
	}

	@Override
	public String toString() {
		return "HTTPRequest [method=" + method + ", path=" + path + ", httpVersion=" + httpVersion + ", headers="
				+ headers +"]";
	}
	
	
    
}
