package serverHTTPS.model;

import java.nio.file.Path;

public class MultipartFile {
	private String originalFilename;
	private ContentType contentType;
	private byte[] data;
	private Path savedPath;
	
	public MultipartFile(String originalFilename, ContentType contentType, byte[] data) {
		this.originalFilename = originalFilename;
		this.contentType = contentType;
		this.data = data;
	}
	
	public String getOriginalFilename() {
		return originalFilename;
	}
	public void setOriginalFilename(String originalFilename) {
		this.originalFilename = originalFilename;
	}
	public ContentType getContentType() {
		return contentType;
	}
	public void setContentType(ContentType contentType) {
		this.contentType = contentType;
	}
	public byte[] getData() {
		return data;
	}
	public void setData(byte[] data) {
		this.data = data;
	}
	public Path getSavedPath() {
		return savedPath;
	}
	public void setSavedPath(Path savedPath) {
		this.savedPath = savedPath;
	}
	
	
	
}
