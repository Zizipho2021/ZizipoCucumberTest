package utils;

/**
 * ScenarioContext is used to share data between different step definitions
 * in the same scenario execution
 */
public class ScenarioContext {
    private static final ThreadLocal<String> generatedEmail = new ThreadLocal<>();

    public static void setGeneratedEmail(String email) {
        generatedEmail.set(email);
    }

    public static String getGeneratedEmail() {
        return generatedEmail.get();
    }

    public static void clearGeneratedEmail() {
        generatedEmail.remove();
    }
}

