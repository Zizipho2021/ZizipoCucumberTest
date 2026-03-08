package utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class EmailStorage {

    // Updated to use data.json in utils folder
    private static final String EMAIL_STORAGE_FILE = "src/test/java/utils/data.json";
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    /**
     * Store the generated email to a JSON file
     */
    public static void saveGeneratedEmail(String email) {
        saveGeneratedEmailAndPassword(email, null);
    }

    /**
     * Store the generated email and password to a JSON file
     */
    public static void saveGeneratedEmailAndPassword(String email, String password) {
        try {
            Map<String, Object> data = new HashMap<>();
            data.put("lastGeneratedEmail", email);
            if (password != null) {
                data.put("lastGeneratedPassword", password);
            }
            data.put("timestamp", System.currentTimeMillis());
            data.put("dateTime", new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new java.util.Date()));

            // Write to data.json file in utils folder
            try (FileWriter fileWriter = new FileWriter(EMAIL_STORAGE_FILE)) {
                gson.toJson(data, fileWriter);
                System.out.println("✓ Generated credentials stored in: " + EMAIL_STORAGE_FILE);
                System.out.println("  Email: " + email);
                if (password != null) {
                    System.out.println("  Password: " + password);
                }
            }
        } catch (IOException e) {
            System.out.println("⚠ Failed to store generated credentials: " + e.getMessage());
            throw new RuntimeException("Failed to save generated credentials to JSON file", e);
        }
    }

    /**
     * Retrieve the last generated email from JSON file
     */
    public static String getLastGeneratedEmail() {
        try {
            File file = new File(EMAIL_STORAGE_FILE);
            if (!file.exists()) {
                System.out.println("⚠ Email storage file not found: " + EMAIL_STORAGE_FILE);
                return null;
            }

            try (FileReader fileReader = new FileReader(file)) {
                Map<String, Object> data = gson.fromJson(fileReader, Map.class);
                if (data != null && data.containsKey("lastGeneratedEmail")) {
                    String email = (String) data.get("lastGeneratedEmail");
                    System.out.println("✓ Retrieved generated email from file: " + email);
                    return email;
                }
            }
        } catch (IOException e) {
            System.out.println("⚠ Failed to retrieve generated email: " + e.getMessage());
        }
        return null;
    }

    /**
     * Retrieve the last generated password from JSON file
     */
    public static String getLastGeneratedPassword() {
        try {
            File file = new File(EMAIL_STORAGE_FILE);
            if (!file.exists()) {
                System.out.println("⚠ Password storage file not found: " + EMAIL_STORAGE_FILE);
                return null;
            }

            try (FileReader fileReader = new FileReader(file)) {
                Map<String, Object> data = gson.fromJson(fileReader, Map.class);
                if (data != null && data.containsKey("lastGeneratedPassword")) {
                    String password = (String) data.get("lastGeneratedPassword");
                    System.out.println("✓ Retrieved generated password from file: " + password);
                    return password;
                }
            }
        } catch (IOException e) {
            System.out.println("⚠ Failed to retrieve generated password: " + e.getMessage());
        }
        return null;
    }

    /**
     * Clear the email storage file
     */
    public static void clearStorage() {
        try {
            File file = new File(EMAIL_STORAGE_FILE);
            if (file.exists() && file.delete()) {
                System.out.println("✓ Email storage cleared");
            }
        } catch (Exception e) {
            System.out.println("⚠ Failed to clear email storage: " + e.getMessage());
        }
    }

    /**
     * Get the storage file path
     */
    public static String getStorageFilePath() {
        return EMAIL_STORAGE_FILE;
    }
}

