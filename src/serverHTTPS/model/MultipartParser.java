package serverHTTPS.model;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class MultipartParser {

    private byte[] bodyBytes;
    private String contentTypeHeader;

    public MultipartParser(byte[] bodyBytes, String contentTypeHeader) {
        this.bodyBytes = bodyBytes;
        this.contentTypeHeader = contentTypeHeader;
    }

    public List<MultipartFile> parseAndSave(String baseDirectory) throws IOException {

        List<MultipartFile> files = new ArrayList<>();

        String boundaryStr = "--" + contentTypeHeader.split("boundary=")[1];
        byte[] boundary = boundaryStr.getBytes(StandardCharsets.ISO_8859_1);

        int pos = 0;

        while (true) {

            int boundaryStart = indexOf(bodyBytes, boundary, pos);
            if (boundaryStart < 0) break;

            int partStart = boundaryStart + boundary.length + 2; // \r\n
            int nextBoundary = indexOf(bodyBytes, boundary, partStart);
            if (nextBoundary < 0) break;

            byte[] part = Arrays.copyOfRange(bodyBytes, partStart, nextBoundary);

            byte[] doubleCRLF = "\r\n\r\n".getBytes(StandardCharsets.ISO_8859_1);
            int headerEnd = indexOf(part, doubleCRLF, 0);
            if (headerEnd < 0) {
                pos = nextBoundary;
                continue;
            }

            String headers = new String(part, 0, headerEnd, StandardCharsets.ISO_8859_1);

            int contentStart = headerEnd + doubleCRLF.length;
            int contentEnd = part.length - 2; 
            byte[] content = Arrays.copyOfRange(part, contentStart, contentEnd);

            String filename = extractFilename(headers);

            
            if (filename == null) {
                pos = nextBoundary;
                continue;
            }

            
            ContentType ct = getContentTypeFromFilename(filename);
            if (ct == null) {
                pos = nextBoundary;
                continue;
            }

            String folder;
            switch (ct) {
                case JPG:
                case JPEG:
                case PNG:
                case SVG:
                    folder = "imgs";
                    break;
                case MP4:
                    folder = "vids";
                    break;
                case MP3:
                    folder = "audios";
                    break;
                default:
                	pos = nextBoundary;
                continue;
              
            }

            Path uploadDir = Paths.get(baseDirectory, folder);
            Files.createDirectories(uploadDir);

           
           

            Path savedPath = uploadDir.resolve(filename);
            Files.write(savedPath, content);

            MultipartFile filePart = new MultipartFile(filename, ct, content);
            filePart.setSavedPath(savedPath);
            files.add(filePart);


            pos = nextBoundary;
        }

        return files;
    }

    

    private ContentType getContentTypeFromFilename(String filename) {
        int dotIndex = filename.lastIndexOf('.');
        if (dotIndex < 0) return null;
        String ext = filename.substring(dotIndex + 1).toLowerCase();
        return ContentType.getContentType(ext);
    }

    private String extractFilename(String headers) {
        String key = "filename=\"";
        int idx = headers.indexOf(key);
        if (idx < 0) return null;
        int start = idx + key.length();
        int end = headers.indexOf("\"", start);
        return end < 0 ? null : headers.substring(start, end);
    }

    private int indexOf(byte[] array, byte[] pattern, int start) {
        outer:
        for (int i = start; i <= array.length - pattern.length; i++) {
            for (int j = 0; j < pattern.length; j++) {
                if (array[i + j] != pattern[j]) continue outer;
            }
            return i;
        }
        return -1;
    }
}
