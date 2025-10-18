package com.example.filevalidation.validator;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;

public class FileTypeDetector {

    public static String detect(MultipartFile file) throws IOException {
        String mimeType = file.getContentType();
        String extension = getExtension(file.getOriginalFilename());

        // fallback to probe content type if not provided
        if (mimeType == null && file.getResource().exists()) {
            mimeType = Files.probeContentType(file.getResource().getFile().toPath());
        }

        mimeType = (mimeType == null) ? "" : mimeType.toLowerCase();
        extension = (extension == null) ? "" : extension.toLowerCase();

        // CSV
        if (mimeType.contains("csv") || extension.equals("csv"))
            return "CSV";

        // Excel
        if (mimeType.contains("spreadsheet") || extension.equals("xlsx") || extension.equals("xls"))
            return "XLSX";

        // Text
        if (mimeType.contains("plain") || extension.equals("txt"))
            return "TXT";

        // Images
        if (mimeType.contains("jpeg") || extension.equals("jpg"))
            return "JPG";
        if (mimeType.contains("png"))
            return "PNG";

        // PDF
        if (mimeType.contains("pdf") || extension.equals("pdf"))
            return "PDF";

        // JSON
        if (mimeType.contains("json") || extension.equals("json"))
            return "JSON";

        // XML
        if (mimeType.contains("xml") || extension.equals("xml"))
            return "XML";

        return "UNKNOWN";
    }

    private static String getExtension(String fileName) {
        if (fileName == null) return "";
        int idx = fileName.lastIndexOf('.');
        return idx >= 0 ? fileName.substring(idx + 1) : "";
    }
}
