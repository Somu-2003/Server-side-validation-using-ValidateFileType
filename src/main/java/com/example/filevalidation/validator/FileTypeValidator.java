package com.example.filevalidation.validator;

import com.example.filevalidation.annotation.ValidateFileType;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.web.multipart.MultipartFile;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

public class FileTypeValidator implements ConstraintValidator<ValidateFileType, MultipartFile> {

    private Set<String> allowedTypes;

    @Override
    public void initialize(ValidateFileType constraintAnnotation) {
        this.allowedTypes = Arrays.stream(constraintAnnotation.allowedTypes())
                .map(String::toUpperCase)
                .collect(Collectors.toSet());
    }

    @Override
    public boolean isValid(MultipartFile file, ConstraintValidatorContext context) {
        if (file == null || file.isEmpty()) {
            // let @NotNull or other validation handle this
            return true;
        }

        try {
            String detectedType = FileTypeDetector.detect(file);

            if (!allowedTypes.contains(detectedType)) {
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate(
                                "Unsupported file type: " + detectedType + ". Allowed: " + allowedTypes)
                        .addConstraintViolation();
                return false;
            }

            return true;

        } catch (Exception e) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("File validation error: " + e.getMessage())
                    .addConstraintViolation();
            return false;
        }
    }
}
