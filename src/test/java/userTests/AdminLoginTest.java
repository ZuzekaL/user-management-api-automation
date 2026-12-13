package userTests;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import requestBuilder.AdminRequestBuilder;
import config.EnvironmentConfig;
import config.AuthManager;

/**
 * Contains automated tests for Super Admin authentication.
 */
public class AdminLoginTest {

    /**
     * Verifies that the existing Super Admin can log in successfully.
     */
    @Test
    public void adminLoginTest() {

        // Send the admin login request
        Response response = AdminRequestBuilder.adminLogin();

        // Verify that the API returns HTTP status code 200
        Assert.assertEquals(
                response.getStatusCode(),
                200,
                "Expected HTTP status 200 for successful admin login"
        );

        // Verify that the API reports a successful login
        Assert.assertTrue(
                response.jsonPath().getBoolean("success"),
                "Admin login should be successful"
        );

        // Extract the authentication token from the response
        String token = response.jsonPath().getString("data.token");

        // Verify that the authentication token was returned
        Assert.assertNotNull(
                token,
                "Authentication token should not be null"
        );

        Assert.assertFalse(
                token.isBlank(),
                "Authentication token should not be empty"
        );

        // Verify that the authenticated email matches the configured admin email
        Assert.assertEquals(
                response.jsonPath().getString("data.user.email"),
                EnvironmentConfig.getAdminEmail(),
                "Authenticated email should match the configured admin email"
        );

        // Confirm successful authentication without printing the token
        System.out.println("Super Admin login successful.");
        System.out.println("Admin authentication token received.");
    }


    /**
     * Verifies that AuthManager can retrieve and reuse
     * the Super Admin authentication token.
     */
    @Test
    public void getAdminTokenTest() {

        // Retrieve the admin authentication token
        String token = AuthManager.getAdminToken();

        // Verify that the token is not null
        Assert.assertNotNull(
                token,
                "Admin token should not be null"
        );

        // Verify that the token is not empty
        Assert.assertFalse(
                token.isBlank(),
                "Admin token should not be empty"
        );

        System.out.println("AuthManager retrieved the admin token successfully.");
    }

}
