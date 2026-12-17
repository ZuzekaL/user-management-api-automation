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
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.Allure;
/**
 * Contains automated tests for admin user approval.
 */
public class ApproveUserTest {

    /**
     * Verifies that the Super Admin can approve
     * a newly registered user.
     */

    @Epic("User Management API")
    @Feature("User Approval")
    @Story("Approve Registered User")
    @Description("Verifies that a newly registered user can be successfully approved by a Super Admin.")
    @Test
    public void approveUserTest() {

        // Generate random user registration details
        String firstName = TestDataGenerator.generateFirstName();
        String lastName = TestDataGenerator.generateLastName();
        String email = TestDataGenerator.generateUniqueEmail();
        String password = TestDataGenerator.generatePassword();

        // Retrieve the ID of the "Do Not Use" group
        String groupId = GroupRequestBuilder.getGroupIdByName("Do Not Use");

        // Build the registration payload
        Map<String, Object> registrationPayload = UserPayloadBuilder.createRegistrationPayload(
                        firstName,
                        lastName,
                        email,
                        password,
                        password,
                        groupId
                );

        // Register the new user
        Response registrationResponse = Allure.step("Register a user for the approval scenario",
                () -> UserRequestBuilder.registerUser(registrationPayload )
        );
        registrationResponse.then().log().all();

        // Verify that registration was successful
        Assert.assertEquals(registrationResponse.getStatusCode(),
                201,
                "User registration should return HTTP 201"
        );

        // Extract the newly registered user's ID
        String userId = registrationResponse.jsonPath().getString("data.id");

        Assert.assertNotNull(userId, "Registered user ID should not be null"
        );

        // Retrieve the Super Admin authentication token
        String adminToken = Allure.step("Authenticate as Super Admin",
                () -> AuthManager.getAdminToken()
        );

        // Send the approval request
        Response approvalResponse = Allure.step("Approve the registered user",
                () -> AdminRequestBuilder.approveUser(userId, adminToken)
        );

        // Print the approval response for inspection
        approvalResponse.then().log().all();

        // Verify that the API successfully approved the user
        Allure.step("Verify that the user was successfully approved", () -> {
            Assert.assertEquals(approvalResponse.getStatusCode(),
                    200,
                    "User approval should return HTTP 200"
            );

            Assert.assertTrue(approvalResponse.jsonPath().getBoolean("success"),
                    "Approval should be successful"
            );

            Assert.assertEquals(approvalResponse.jsonPath().getString("data.id"),
                    userId,
                    "The approved user ID should match the registered user ID"
            );

            Assert.assertEquals(approvalResponse.jsonPath().getString("data.approvalStatus"),
                    "approved",
                    "User approval status should be approved"
            );
        });

        // Print confirmation without exposing credentials or tokens
        System.out.println("User registration approved successfully.");
        System.out.println("Approved User ID: " + userId);
        System.out.println("Approved User Email: " + email);
    }
}
