package serverHTTPS.model;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import network.Wifi;

import java.io.OutputStream;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

import serverHTTPS.util.DatabaseUtil;
import serverHTTPS.util.FileUtil;
import serverHTTPS.util.PHPResult;

public class HTTPResponse {
	private HTTPVersion httpVersion;
	private HTTPStatusCode status;
	private Map<String, String> headers;
	private byte[] body;
	private HTTPRequest httpRequest;
	
	public HTTPResponse(HTTPRequest httpRequest) {
		this.httpVersion = HTTPVersion.HTTP_1_1;
		headers = new HashMap<>();
		this.httpRequest = httpRequest;
		parse();
	}

	private void parse() {
		this.headers.put("Date", Config.date);
		this.headers.put("Server", Config.serverName);
		this.headers.put("Connection", "close");
		
		status = HTTPRequestValidator.validate(httpRequest);
				
		if(status != HTTPStatusCode.STATUS_CODE_200) {
			body = Config.getHTML(HTTPRequestValidator.validate(httpRequest)).getBytes();
			this.headers.put("Content-Type", ContentType.HTML.toString());
			this.headers.put("Content-Length", String.valueOf(body.length));
			
		}else {
			HTTPMethods httpMethod = HTTPMethods.getMethods(httpRequest.getMethod());
			
			switch(httpMethod) {
				case GET : methodGet(); break;
				case POST : methodPost(); break;
			}
		}
		
	}

	private void methodPost()  {
		execute();
	}
	
	public void execute() {
		String path ="res"+httpRequest.getPath();
		
		String fileParts[] = path.split("/");
		Directory directory = Directory.getDirectory(fileParts[1]);
		
		
			switch(fileParts.length) {
				case 2: handleDirectory(directory.toString(), "index.php"); break;
				case 3: handleDirectory(directory.toString(), fileParts[2]); break;
			}
	}

	private void methodGet() {
		execute();
	}
	
	
	private void handleDirectory(String directory, String fileName) {
		ContentType contentType = ContentType.getContentType(fileName);
		String filePath = "res/"+directory+"/"+fileName;
		
		switch(contentType) {
			case HTML:
			case CSS:
			case JS:
			case SVG:
			case JSON:
			case JPEG:
			case PNG:
			case JPG:
			case MP3:
			case MP4:
				body = FileUtil.getBinary(filePath);
				headers.put("Content-Type", contentType.toString());
			break;
			
			case PHP: {
			    PHPResult phpResult = PHPResult.executePhp(httpRequest, filePath);

			    body = phpResult.getBody();
			    
			   String phpContentType = phpResult.getContentType();
			    
			    if (phpContentType != null && !phpContentType.isEmpty()) {
			        headers.put("Content-Type", phpContentType);
			    } else {
			        headers.put("Content-Type", ContentType.PHP.toString());
			    }
			    
			    headers.put("Content-Type", phpContentType);
			    

			    
			    if (phpResult.statusCode != 200) {
			        this.status = HTTPStatusCode.fromCode(phpResult.statusCode);
			    }

			    
			    if (phpResult.location != null) {
			        headers.put("Location", phpResult.location);
			    }

			    if (phpResult.getSetCookie() != null) {
			        headers.put("Set-Cookie", phpResult.getSetCookie());
			    }

			    if (body == null) body = new byte[0];
			    break;
			}


				
		}
		
		
		headers.put("Content-Length" , String.valueOf(body.length));
	}
	
	public void send(OutputStream out) throws IOException {

	    // 1) Costruzione della status line
	    StringBuilder response = new StringBuilder();
	    response.append(httpVersion.toString())       
	            .append(" ")
	            .append(status.getStatusCode())             
	            .append(" ")
	            .append(status.getResponsePhrase())           
	            .append("\r\n");

	    
	    for (Map.Entry<String, String> entry : headers.entrySet()) {
	        response.append(entry.getKey())
	                .append(": ")
	                .append(entry.getValue())
	                .append("\r\n");
	    }

	    
	    response.append("\r\n");

	    
	    out.write(response.toString().getBytes(StandardCharsets.UTF_8));

	    
	    if (body != null) {
	        out.write(body);
	    }

	    out.flush();
	}

	
	
	
	
}
