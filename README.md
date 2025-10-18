@ValidateFileType — Server-Side File Type Validation
## Overview
 @ValidateFileType` is a server-side validation annotation for **Spring Boot** applications that ensures uploaded files are of the correct and safe types before being processed.  

## Key Capabilities

- Validates the real file type (not just file extension).
- Supports common formats: CSV, Excel, Text, Image, and PDF.
- Allows developers to configure which file types are acceptable.
- Integrates seamlessly with Spring Boot’s validation framework (`@Valid`).
- Returns standardized 400 Bad Request errors on invalid uploads.
- Fully reusable across any Spring Boot project.

## How It Works

When a user uploads a file:

1. The annotation inspects the uploaded file’s **MIME type** and **extension**.
2. It compares them against the allowed file types configured by the developer.
3. If the file type matches → upload proceeds normally.
4. If not → validation fails before controller logic executes, and Spring returns a 400 Bad Request response with a descriptive message.

## Typical Use Cases

### 1. CSV or Excel Uploads
Used for uploading transaction, report, or invoice data.  
Only `.csv`, `.xls`, and `.xlsx` files are accepted.  
Any image or PDF file is automatically rejected.

### 2. Text File Uploads
Used for uploading configuration or log files.  
Only plain text files (`.txt`) are permitted.  
Other file formats trigger validation failure.

### 3. Image Uploads
Used for uploading user profile pictures, scanned documents, or photos.  
Only `.jpg` and `.png` files are accepted.  
Non-image uploads are blocked automatically.

### 4. PDF Uploads
Used for uploading receipts, contracts, or reports.  
Only `.pdf` files are accepted; all others are rejected.

### 5. Mixed-Type Uploads
Used for flexible endpoints that allow both documents and images.  
Can accept `.csv`, `.pdf`, `.jpg`, `.png`, `.xlsx` together.  
Validation automatically blocks anything outside these formats.

##  Validation Behavior

- **Valid file:** Upload succeeds and continues to processing logic.
- **Invalid file:** Validation stops the request immediately.
- **Response:** HTTP 400 Bad Request with a descriptive message.
- **Example Message:**  
  “Unsupported file type: PNG. Allowed: [CSV, XLSX, PDF]”
- **Empty file:** Skipped or handled by `@NotNull` if required.

## Supported File Types

| Category | File Type | Example Extension | Typical Usage |
|-----------|------------|-------------------|----------------|
| Spreadsheet | CSV, XLSX | .csv, .xlsx | Financial reports, data sheets |
| Document | PDF, TXT | .pdf, .txt | Documents, logs, text notes |
| Image | JPG, PNG | .jpg, .png | Profile photos, scanned docs |
| Data | JSON, XML | .json, .xml | API imports, structured data |
| Other (optional) | ZIP, DOCX | .zip, .docx | Archives, Word documents |

Developers can extend the detection logic to include additional formats as needed.

##  Error Response Behavior

When validation fails:

- **Status Code:** 400 (Bad Request)
- **Response Message:** Descriptive message explaining why the upload failed.
- **Example:**  
  “Unsupported file type: UNKNOWN. Allowed: [CSV, XLSX, PDF]”

The developer does not need to manually handle these exceptions — they are automatically managed by Spring’s validation framework.

## Testing Procedure (Postman)

1. Launch your Spring Boot application.
2. Open **Postman**.
3. Set method to **POST** and target your upload endpoint (e.g., `http://localhost:8080/api/files/upload`).
4. Under **Body → form-data**, add:
    - Key: `file`
    - Type: `File`
    - Value: Choose any file from your system.
5. Click **Send**.

**Expected results:**
- If the uploaded file is valid → 200 OK with success message.
- If the file type is invalid → 400 Bad Request with validation message.

##  Common Developer Scenarios
| Scenario | Expected Behavior |
|-----------|------------------|
| Upload `.csv` when only CSV is allowed | Passes validation |
| Upload `.jpg` when only CSV is allowed | Fails validation |
| Upload `.xlsx` when both CSV and XLSX are allowed | Passes validation |
| Upload `.exe` when only document types are allowed | Fails validation |
| Upload `.pdf` when not listed | Fails validation |
