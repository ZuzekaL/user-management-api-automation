
package config;

import io.github.cdimascio.dotenv.Dotenv;

/**
 * Reads environment configuration and credentials
 * from the project's .env file.
 */
public class EnvironmentConfig {

    // Load environment variables from the .env file
    private static final Dotenv dotenv =
            Dotenv.configure()
                    .ignoreIfMissing()
                    .load();

    /**
     * Retrieves a required configuration value.
     *
     * @param key Name of the environment variable.
     * @return Value stored in the .env file.
     */
    private static String getRequiredValue(String key) {

        // First, check the system environment variables
        String value = System.getenv(key);

        // If not found, retrieve the value from the .env file
        if (value == null || value.isBlank()) {
            value = dotenv.get(key);
        }

        // Stop execution if the configuration value is missing
        if (value == null || value.isBlank()) {
            throw new IllegalStateException(
                    "Missing environment variable: " + key
            );
        }

        return value;
    }

    /**
     * Retrieves the API base URL.
     */
    public static String getBaseUrl() {
        return getRequiredValue("BASE_URL");
    }

    /**
     * Retrieves the existing Super Admin email.
     */
    public static String getAdminEmail() {
        return getRequiredValue("ADMIN_EMAIL");
    }

    /**
     * Retrieves the existing Super Admin password.
     */
    public static String getAdminPassword() {
        return getRequiredValue("ADMIN_PASSWORD");
    }
}
