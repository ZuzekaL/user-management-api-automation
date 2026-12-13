package userTests;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import requestBuilder.AdminRequestBuilder;
import requestBuilder.GroupRequestBuilder;
import requestBuilder.UserRequestBuilder;
import payloadBuilder.UserPayloadBuilder;
import utils.TestDataGenerator;
import config.AuthManager;

import java.util.Map;

/**
 * Tests the process of assigning an Admin role to a user.
 */
public class UpdateUserRoleTest {

    @Test
    public void updateUserRoleTest() {

        // Generate new user registration details
        String firstName = TestDataGenerator.generateFirstName();
        String lastName = TestDataGenerator.generateLastName();
        String email = TestDataGenerator.generateUniqueEmail();
        String password = TestDataGenerator.generatePassword();

        // Retrieve the student group ID
        String groupId =
                GroupRequestBuilder.getGroupIdByName("Do Not Use");

        // Build the registration payload
        Map<String, Object> payload =
                UserPayloadBuilder.createRegistrationPayload(
                        firstName,
                        lastName,
                        email,
                        password,
                        password,
                        groupId
                );

        // Register the new user
        Response registrationResponse =
                UserRequestBuilder.registerUser(payload);
// Print the registration response to identify why the API returned 400
        registrationResponse.then().log().all();
        Assert.assertEquals(
                registrationResponse.getStatusCode(),
                201,
                "User registration should return HTTP 201"
        );

        // Extract the newly registered user's ID
        String userId =
                registrationResponse.jsonPath().getString("data.id");

        Assert.assertNotNull(
                userId,
                "Registered user ID should not be null"
        );

        // Retrieve the Super Admin authentication token
        String adminToken = AuthManager.getAdminToken();

        // Approve the newly registered user
        Response approvalResponse =
                AdminRequestBuilder.approveUser(userId, adminToken);

        Assert.assertEquals(
                approvalResponse.getStatusCode(),
                200,
                "User approval should return HTTP 200"
        );

        // Assign the Admin role to the approved user
        Response roleResponse =
                AdminRequestBuilder.updateUserRole(
                        userId,
                        "admin",
                        adminToken
                );

        // Print the role-update response
        roleResponse.then().log().all();

        // Verify that the role update was successful
        Assert.assertEquals(
                roleResponse.getStatusCode(),
                200,
                "Role update should return HTTP 200"
        );

        // Verify that the user was assigned the Admin role
        Assert.assertEquals(
                roleResponse.jsonPath().getString("data.role"),
                "admin",
                "User role should be updated to admin"
        );

        // Verify the API reports success
        Assert.assertTrue(
                roleResponse.jsonPath().getBoolean("success"),
                "Role update should be successful"
        );

        // Log in using the newly created Admin user's credentials
        Response loginResponse =
                UserRequestBuilder.loginUser(email, password);

// Print the login response
        loginResponse.then().log().all();

// Verify that login was successful
        Assert.assertEquals(
                loginResponse.getStatusCode(),
                200,
                "Admin user login should return HTTP 200"
        );

// Verify the API reports successful login
        Assert.assertTrue(
                loginResponse.jsonPath().getBoolean("success"),
                "Admin user login should be successful"
        );

// Verify that an authentication token was returned
        String userToken =
                loginResponse.jsonPath().getString("data.token");

        Assert.assertNotNull(
                userToken,
                "Admin user login should return an authentication token"
        );

        Assert.assertFalse(
                userToken.isBlank(),
                "Authentication token should not be blank"
        );

// Verify that the logged-in user's role is Admin
        Assert.assertEquals(
                loginResponse.jsonPath().getString("data.user.role"),
                "admin",
                "Logged-in user should have the Admin role"
        );

        System.out.println("User successfully registered, approved and assigned Admin role.");
        System.out.println("User ID: " + userId);
        System.out.println("User Email: " + email);
    }
}
