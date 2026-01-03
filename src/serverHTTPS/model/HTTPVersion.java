package serverHTTPS.model;

public enum HTTPVersion {
	HTTP_1_1("HTTP/1.1"), HTTP_2("HTTP/2"), HTTP_3("HTTP/3");
	private String httpVersion;
	
	
	HTTPVersion(String httpVersion) {
		this.httpVersion = httpVersion;
	}


	public String getHttpVersion() {
		return httpVersion;
	}
	
	public String toString() {
		return httpVersion;
	}
	
	public static boolean existHttpVersion(String httpVersion) {
		for(HTTPVersion httpV: values()) {
			if(httpVersion.equals(httpV.getHttpVersion())) {
				return true;
			}
		}
		
		return false;
	}


	public static HTTPVersion getHTTPVersion(String httpVersion) {
		HTTPVersion findVersion = null;
		for(HTTPVersion httpV: values()) {
			if(httpV.getHttpVersion().equals(httpVersion)) {
				findVersion  =httpV;
			}
		}
		
		return findVersion;
	}
	
	
	
	
}
