package utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

/**
 * Utility class to generate unique email addresses for test registrations
 */
public class EmailGenerator {

    private static final String EMAIL_DOMAIN = "testuser.com";
    private static final String EMAIL_PREFIX = "testuser";

    /**
     * Generates a unique email based on timestamp and UUID
     * Format: testuser_20260222_145230_a1b2c3d4@testuser.com
     *
     * @return Unique email address
     */
    public static String generateUniqueEmail() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyyMMdd");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HHmmss");

        String date = now.format(dateFormatter);
        String time = now.format(timeFormatter);
        String uuid = UUID.randomUUID().toString().substring(0, 8).toLowerCase();

        return String.format("%s_%s_%s_%s@%s", EMAIL_PREFIX, date, time, uuid, EMAIL_DOMAIN);
    }

    /**
     * Generates email with custom prefix
     * Format: customprefix_20260222_145230_a1b2c3d4@testuser.com
     *
     * @param prefix Custom prefix for the email
     * @return Unique email address with custom prefix
     */
    public static String generateUniqueEmailWithPrefix(String prefix) {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyyMMdd");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HHmmss");

        String date = now.format(dateFormatter);
        String time = now.format(timeFormatter);
        String uuid = UUID.randomUUID().toString().substring(0, 8).toLowerCase();

        return String.format("%s_%s_%s_%s@%s", prefix, date, time, uuid, EMAIL_DOMAIN);
    }

    /**
     * Generates email with custom domain
     * Format: testuser_20260222_145230_a1b2c3d4@customdomain.com
     *
     * @param domain Custom domain for the email
     * @return Unique email address with custom domain
     */
    public static String generateUniqueEmailWithDomain(String domain) {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyyMMdd");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HHmmss");

        String date = now.format(dateFormatter);
        String time = now.format(timeFormatter);
        String uuid = UUID.randomUUID().toString().substring(0, 8).toLowerCase();

        return String.format("%s_%s_%s_%s@%s", EMAIL_PREFIX, date, time, uuid, domain);
    }

    /**
     * Generates email with both custom prefix and domain
     * Format: customprefix_20260222_145230_a1b2c3d4@customdomain.com
     *
     * @param prefix Custom prefix for the email
     * @param domain Custom domain for the email
     * @return Unique email address with custom prefix and domain
     */
    public static String generateUniqueEmail(String prefix, String domain) {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyyMMdd");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HHmmss");

        String date = now.format(dateFormatter);
        String time = now.format(timeFormatter);
        String uuid = UUID.randomUUID().toString().substring(0, 8).toLowerCase();

        return String.format("%s_%s_%s_%s@%s", prefix, date, time, uuid, domain);
    }

    /**
     * Generates a simple UUID-based unique email
     * Format: testuser_a1b2c3d4f5e6g7h8@testuser.com
     *
     * @return Unique email address with UUID
     */
    public static String generateSimpleUniqueEmail() {
        String uuid = UUID.randomUUID().toString().replace("-", "").toLowerCase();
        return String.format("%s_%s@%s", EMAIL_PREFIX, uuid.substring(0, 16), EMAIL_DOMAIN);
    }
}

