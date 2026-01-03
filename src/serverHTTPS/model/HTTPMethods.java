package serverHTTPS.model;

public enum HTTPMethods {
	GET("GET"), POST("POST"), PUT("PUT"), DELETE("DELETE"), HEAD("HEAD");
	
	private String method;
	
	HTTPMethods(String method) {
		this.method = method;
	}
	
	public String getMethod() {
		return method;
	}
	
	public static boolean existMethod(String method) {
		for(HTTPMethods m : values()) {
			if(method.equals(m.getMethod())) {
				return true;
			}
		}
		
		return false;
	}

	public static HTTPMethods getMethods(String method) {
		HTTPMethods methods = null;
		for(HTTPMethods m : values()) {
			if(method.equals(m.getMethod())) {
				methods = m;
			}
		}
		
		return methods;
	}
}
