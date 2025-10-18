package com.example.filevalidation.annotation;

import com.example.filevalidation.validator.FileTypeValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Target({ElementType.PARAMETER, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = FileTypeValidator.class)
@Documented
public @interface ValidateFileType {

    String message() default "Invalid or unsupported file type";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    /**
     * Allowed file types (e.g., CSV, XLSX, TXT, JPG, PNG, PDF)
     */
    String[] allowedTypes();
}
