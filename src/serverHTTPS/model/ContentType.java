package serverHTTPS.model;

public enum ContentType {
	
	// Documents
	HTML("text/html; charset=UTF-8", "html"), CSS("text/css", "css"), JS("application/javascript", "js"), JSON("application/json; charset=UTF-8", "json"), PHP("text/html; charset=UTF-8","php"), TEXT("text/plain", "txt"),
	
	//Image
	JPEG("image/jpeg", "jpeg"), JPG("image/jpeg", "jpg"), PNG("image/png","png"), SVG("image/svg+xml", "svg"),
	
	//Video/Audio
	MP3("audio/mpeg", "mp3"), MP4("video/mp4", "mp4")
	
	//FORM
;
	
	
	
	private String contentType;
	private String fileType;
	
	ContentType(String contentType, String fileType) {
		this.contentType= contentType;
		this.fileType =fileType;
	}
	

	public String getContentType() {
		return contentType;
	}

	public String getFileType() {
		return fileType;
	}
	
	public String toString() {
		return contentType;
	}

	public static ContentType getContentType(String fileName) {
	    int lastDot = fileName.lastIndexOf(".");
	    if (lastDot == -1) return TEXT;

	    String ext = fileName.substring(lastDot + 1).toLowerCase();

	    for (ContentType ct : values()) {
	        if (ct.getFileType().equals(ext)) {
	            return ct;
	        }
	    }
	    return TEXT;
	}
	
	public static ContentType get(String contentType) {
		ContentType cType = null;
		
		for(ContentType ct : values()) {
			if(ct.getContentType().equals(contentType)) {
				cType = ct;
			}
		}
		
		return cType;
	}

	
	
	

}
