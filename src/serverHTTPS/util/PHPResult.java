package serverHTTPS.util;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Map;

import serverHTTPS.model.HTTPRequest;

public class PHPResult {

    private byte[] body;
    private String setCookie;
    private String contentType;   
    public int statusCode = 200;   
    public String location;

    public static PHPResult executePhp(HTTPRequest httpRequest, String scriptPath) {
        PHPResult result = new PHPResult();

        try {
            // Esegui php-cgi con -f
            ProcessBuilder pb = new ProcessBuilder("C:\\php\\php-cgi.exe", "-f", scriptPath);

            Map<String, String> env = pb.environment();
            env.put("GATEWAY_INTERFACE", "CGI/1.1");
            env.put("REDIRECT_STATUS", "200");
            env.put("SCRIPT_FILENAME", new File(scriptPath).getAbsolutePath());
            env.put("SCRIPT_NAME", scriptPath);
            env.put("SERVER_PROTOCOL", httpRequest.getHttpVersion());
            env.put("REQUEST_METHOD", httpRequest.getMethod());
            env.put("DOCUMENT_ROOT", "D:/servers/serverHTTP2/res");

            String cookie = httpRequest.getHeaders().get("Cookie");
            if (cookie != null) {
                env.put("HTTP_COOKIE", cookie);
            }

            byte[] requestBody = httpRequest.getBody();
            if (requestBody != null && requestBody.length > 0) {
                env.put("CONTENT_LENGTH", String.valueOf(requestBody.length));
                env.put("CONTENT_TYPE", httpRequest.getHeaders()
                        .getOrDefault("Content-Type", "application/x-www-form-urlencoded"));
            }

            pb.redirectErrorStream(true);
            Process process = pb.start();

            if (requestBody != null && requestBody.length > 0) {
                try (OutputStream os = process.getOutputStream()) {
                    os.write(requestBody);
                    os.flush();
                }
            }

            // Leggi tutto l'output PHP-CGI
            ByteArrayOutputStream buffer = new ByteArrayOutputStream();
            try (InputStream is = process.getInputStream()) {
                is.transferTo(buffer);
            }

            byte[] output = buffer.toByteArray();

            // separa header/body, gestendo \r\n\r\n e \n\n
            int sep = indexOf(output, "\r\n\r\n".getBytes());
            if (sep == -1) sep = indexOf(output, "\n\n".getBytes());

            if (sep != -1) {
                result.body = Arrays.copyOfRange(output, sep + 4, output.length);

                String headers = new String(output, 0, sep, StandardCharsets.UTF_8);
                for (String line : headers.split("\r\n|\n")) {
                    line = line.trim();
                    if (line.toLowerCase().startsWith("set-cookie:")) {
                        result.setCookie = line.substring(11).trim();
                    } else if (line.toLowerCase().startsWith("status:")) {
                        try {
                            result.statusCode = Integer.parseInt(line.split(" ")[1]);
                        } catch (Exception e) {
                            result.statusCode = 200;
                        }
                    } else if (line.toLowerCase().startsWith("location:")) {
                        result.location = line.substring(9).trim();
                    } else if (line.toLowerCase().startsWith("content-type:")) {
                        result.contentType = line.substring(13).trim();
                    }
                }
            } else {
                // Se non ci sono header, tutto è body
                result.body = output;
            }

            // Se Content-Type è null, imposta default
            if (result.contentType == null || result.contentType.isEmpty()) {
                result.contentType = "text/html; charset=UTF-8";
            }

        } catch (Exception e) {
            e.printStackTrace();
            result.body = "<h1>Errore PHP</h1>".getBytes(StandardCharsets.UTF_8);
            result.contentType = "text/html; charset=UTF-8";
            result.statusCode = 500;
        }

        return result;
    }

    // utility per trovare pattern in array di byte
    private static int indexOf(byte[] data, byte[] pattern) {
        outer:
        for (int i = 0; i <= data.length - pattern.length; i++) {
            for (int j = 0; j < pattern.length; j++) {
                if (data[i + j] != pattern[j]) continue outer;
            }
            return i;
        }
        return -1;
    }

    public byte[] getBody() {
        return body;
    }

    public String getSetCookie() {
        return setCookie;
    }

    public void setCookie(String cookie) {
        this.setCookie = cookie;
    }

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }
}
