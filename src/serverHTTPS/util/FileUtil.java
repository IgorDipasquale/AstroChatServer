package serverHTTPS.util;

import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.Map;

import javax.imageio.ImageIO;

import serverHTTPS.model.HTTPRequest;

public class FileUtil {
	
	public static String readFile(String filePath) {
        StringBuilder content = new StringBuilder();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                content.append(line).append("\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return content.toString();
    }
	
	public static byte[] getBinary(String filePath) {
	    try {
	        return Files.readAllBytes(Paths.get(filePath));
	    } catch (IOException e) {
	        e.printStackTrace();
	        return null;
	    }
	}


	public static void write(String text, String path) {
		try {
			BufferedWriter wr = new BufferedWriter(new FileWriter(path));
			wr.write(text);
			wr.flush();
			wr.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static boolean existFile(String root, String fileName) {
		File file = new File(root+fileName);
		return file.exists();
	}
	
	




}
