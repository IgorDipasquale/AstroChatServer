package serverHTTPS.model;

public enum Directory {
	
	//FILE 
	LOGIN("login"), REGISTRATION("registration"), HOMEPAGE("homepage"), IMGS("imgs"), AUDIOS("audios"), VIDS("vids"), ASSETS("assets"), API("API");
	
	
	private String directory;
	
	Directory(String directory){
		this.directory = directory;
	}

	
	public String getDirectory() {
		return directory;
	}

	public static Directory getDirectory(String path) {
		Directory directory = null;
		for(Directory d : values()) {
			if(path.contains(d.getDirectory())) {
				directory = d;
				break;
			}
		}
		
		return directory;
	}
	
	public String toString() {
		return directory;
	}

}
