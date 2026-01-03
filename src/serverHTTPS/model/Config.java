package serverHTTPS.model;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class Config {
	public static String date = ZonedDateTime.now().format(DateTimeFormatter.RFC_1123_DATE_TIME);
	
	public static String serverName = "IgorServer/1.0";
	
	
	public static String getHTML(HTTPStatusCode httpStatusCode) {
	    String html = """
	            <!DOCTYPE html>
	            <html lang="it">
	            <head>
	                <meta charset="UTF-8">
	                <title>%d - %s</title>
	                <style>
	                    body { font-family: Arial, sans-serif; background-color: #f2f2f2; text-align: center; padding-top: 100px; }
	                    h1 { color: #d9534f; font-size: 48px; margin-bottom: 10px; }
	                    p { color: #555; font-size: 18px; }
	                </style>
	            </head>
	            <body>
	                <h1>%d</h1>
	                <p>%s</p>
	            </body>
	            </html>
	            """;

	    // 🔹 Inserisce i valori nel template HTML
	    return String.format(html,
	            httpStatusCode.getStatusCode(),
	            httpStatusCode.getResponsePhrase(),
	            httpStatusCode.getStatusCode(),
	            httpStatusCode.getResponsePhrase());
	}


}
