package userTests;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import requestBuilder.AdminRequestBuilder;
import config.EnvironmentConfig;
import config.AuthManager;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;

/**
 * Contains automated tests for Super Admin authentication.
 */
public class AdminLoginTest {

    /**
     * Verifies that the existing Super Admin can log in successfully.
     */
    @Epic("User Management API")
    @Feature("Admin Authentication")
    @Story("Super Admin Login")
    @Description("Verifies that the configured Super Admin can log in successfully, receive an authentication token, and return the correct authenticated email.")
    @Test
    public void adminLoginTest() {

        // Send the admin login request
        Response response = Allure.step(
                "Submit Super Admin login request",
                () -> AdminRequestBuilder.adminLogin()
        );

        // Verify that the API returns HTTP status code 200
        Allure.step("Validate Super Admin authentication response", () -> {

            // Verify HTTP status code
            Assert.assertEquals(response.getStatusCode(), 200,
                    "Expected HTTP status 200 for successful admin login"
            );

            // Verify successful login
            Assert.assertTrue(response.jsonPath().getBoolean("success"),
                    "Admin login should be successful"
            );

            // Extract the authentication token
            String token = response.jsonPath().getString("data.token");

            // Verify the token was returned
            Assert.assertNotNull(token,
                    "Authentication token should not be null"
            );

            Assert.assertFalse(token.isBlank(),
                    "Authentication token should not be empty"
            );

            // Verify authenticated email
            Assert.assertEquals(
                    response.jsonPath().getString("data.user.email"),
                    EnvironmentConfig.getAdminEmail(),
                    "Authenticated email should match the configured admin email"
            );
        });

        // Confirm successful authentication without printing the token
        System.out.println("Super Admin login successful.");
        System.out.println("Admin authentication token received.");
    }

    /**
     * Verifies that AuthManager can retrieve and reuse
     * the Super Admin authentication token.
     */

    @Epic("User Management API")
    @Feature("Admin Authentication")
    @Story("Retrieve Admin Authentication Token")
    @Description("Verifies that AuthManager can retrieve a valid Super Admin authentication token.")
    @Test
    public void getAdminTokenTest() {

        // Retrieve the admin authentication token
        String token = Allure.step(
                "Retrieve Super Admin authentication token",
                () -> AuthManager.getAdminToken()
        );

        // Verify that the token is not null
        Allure.step("Validate the retrieved Admin authentication token", () -> {

            Assert.assertNotNull(
                    token,
                    "Admin token should not be null"
            );

            Assert.assertFalse(
                    token.isBlank(),
                    "Admin token should not be empty"
            );
        });

        System.out.println("AuthManager retrieved the admin token successfully.");
    }

}
