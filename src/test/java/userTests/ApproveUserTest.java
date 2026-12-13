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
 * Contains automated tests for admin user approval.
 */
public class ApproveUserTest {

    /**
     * Verifies that the Super Admin can approve
     * a newly registered user.
     */
    @Test
    public void approveUserTest() {

        // Generate random user registration details
        String firstName = TestDataGenerator.generateFirstName();
        String lastName = TestDataGenerator.generateLastName();
        String email = TestDataGenerator.generateUniqueEmail();
        String password = TestDataGenerator.generatePassword();

        // Retrieve the ID of the "Do Not Use" group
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

        // Verify that registration was successful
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

        // Send the approval request
        Response approvalResponse =
                AdminRequestBuilder.approveUser(userId, adminToken);

        // Print the approval response for inspection
        approvalResponse.then().log().all();

        // Verify that the API successfully approved the user
        Assert.assertEquals(
                approvalResponse.getStatusCode(),
                200,
                "User approval should return HTTP 200"
        );

        // Print confirmation without exposing credentials or tokens
        System.out.println("User registration approved successfully.");
        System.out.println("Approved User ID: " + userId);
        System.out.println("Approved User Email: " + email);
    }
}
