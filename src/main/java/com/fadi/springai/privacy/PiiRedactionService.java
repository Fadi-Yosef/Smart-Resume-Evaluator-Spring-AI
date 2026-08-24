package com.fadi.springai.privacy;

import org.springframework.stereotype.Service;

import java.util.regex.Pattern;

/**
 * Removes common personal data before any text is sent to the model.
 */
@Service
public class PiiRedactionService {

    public static final String REDACTED = "[REDACTED]";

    private static final Pattern EMAIL = Pattern.compile(
            "[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,}",
            Pattern.CASE_INSENSITIVE);

    private static final Pattern SWEDISH_PERSONAL_IDENTITY_NUMBER = Pattern.compile(
            "\\b\\d{6}[-+]\\d{4}\\b|\\b\\d{8}[-+]\\d{4}\\b");

    private static final Pattern PHONE = Pattern.compile(
            "(?:\\+|00)(?:\\d[\\s().-]?){8,15}\\d|(?<!\\d)(?:0\\d[\\s().-]?){2,4}(?:\\d[\\s().-]?){5,10}\\d");

    private static final Pattern POSTAL_CODE = Pattern.compile("\\b\\d{3}\\s\\d{2}\\b");

    private static final Pattern STREET_ADDRESS = Pattern.compile(
            "(?i)\\b[\\p{L}]+(?:gatan|vägen)\\s+\\d+[\\p{L}\\d-]*\\b"
                    + "|\\b\\d+[\\p{L}\\d-]*\\s+(?:street|st\\.|avenue|ave\\.|road|rd\\.|lane|boulevard)\\b"
                    + "|\\b(?:street|st\\.|avenue|ave\\.|road|rd\\.|lane|boulevard)\\s+\\d+[\\p{L}\\d-]*\\b"
                    + "|\\b(?:P\\.?O\\.?\\s*Box|Box)\\s+\\d+\\b");

    public String redact(String text) {
        if (text == null || text.isBlank()) {
            return text;
        }

        String redacted = EMAIL.matcher(text).replaceAll(REDACTED);
        redacted = SWEDISH_PERSONAL_IDENTITY_NUMBER.matcher(redacted).replaceAll(REDACTED);
        redacted = PHONE.matcher(redacted).replaceAll(REDACTED);
        redacted = STREET_ADDRESS.matcher(redacted).replaceAll(REDACTED);
        redacted = POSTAL_CODE.matcher(redacted).replaceAll(REDACTED);
        return redacted;
    }
}
