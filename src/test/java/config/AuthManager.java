package config;

import io.restassured.response.Response;
import requestBuilder.AdminRequestBuilder;

/**
 * Manages authentication tokens for protected API requests.
 */
public class AuthManager {

    // Store the authenticated admin token
    private static String adminToken;

    /**
     * Retrieves the Super Admin authentication token.
     *
     * @return JWT authentication token.
     */
    public static String getAdminToken() {

        // Login only when no token has been stored
        if (adminToken == null || adminToken.isBlank()) {

            // Authenticate using the existing Super Admin credentials
            Response response = AdminRequestBuilder.adminLogin();

            // Verify that admin authentication was successful
            if (response.getStatusCode() != 200 ||
                    !response.jsonPath().getBoolean("success")) {

                throw new RuntimeException(
                        "Super Admin authentication failed"
                );
            }

            // Extract and store the JWT token
            adminToken = response.jsonPath().getString("data.token");

            // Ensure that a valid token was returned
            if (adminToken == null || adminToken.isBlank()) {
                throw new RuntimeException(
                        "Authentication token was not returned"
                );
            }
        }

        // Return the stored token
        return adminToken;
    }
}
