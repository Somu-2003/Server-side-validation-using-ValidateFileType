package com.example.filevalidation.model;

import com.example.filevalidation.annotation.ValidateFileType;
import org.springframework.web.multipart.MultipartFile;

public class FileUploadRequest {

    @ValidateFileType(allowedTypes = { "CSV", "XLSX","TXT", "JPG", "PNG", "PDF"})
    private MultipartFile file;

    public MultipartFile getFile() {
        return file;
    }

    public void setFile(MultipartFile file) {
        this.file = file;
    }
}
