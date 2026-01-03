package serverHTTPS.model;

public enum HTTPStatusCode {
	
	STATUS_CODE_200(200, "OK"),
    STATUS_CODE_201(201, "Created"),
    STATUS_CODE_204(204, "No Content"),
    STATUS_CODE_301(301, "Moved Permanently"),
    STATUS_CODE_302(302, "Found"),
    STATUS_CODE_400(400, "Bad Request"),
    STATUS_CODE_401(401, "Unauthorized"),
    STATUS_CODE_403(403, "Forbidden"),
    STATUS_CODE_404(404, "Not Found"),
    STATUS_CODE_405(405, "Method Not Allowed"),
    STATUS_CODE_500(500, "Internal Server Error"),
	STATUS_CODE_505(505, "HTTP Version Not Supported"),
	;
	
	private int statusCode;
	private String responsePhrase;
	HTTPStatusCode(int statusCode, String responsePhrase) {
		this.statusCode = statusCode;
		this.responsePhrase = responsePhrase;
	}
	public String getResponsePhrase() {
		return this.responsePhrase;
	}
	public int getStatusCode() {
		return statusCode;
	}
	
	public static boolean existCode(int statusCode) {
		for(HTTPStatusCode httpS : values()) {
			if(statusCode == httpS.getStatusCode()) {
				return true;
			}
		}
		
		return false;
	}
	
	 public static HTTPStatusCode fromCode(int code) {
        for (HTTPStatusCode httpS : values()) {
            if (httpS.getStatusCode() == code) {
                return httpS;
            }
        }
        return null; 
	 }

}
