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
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;

/**
 * Tests the process of assigning an Admin role to a user.
 */
public class UpdateUserRoleTest {

    @Epic("User Management API")
    @Feature("User Role Management")
    @Story("Assign Admin Role to User")
    @Description("Verifies that a newly registered and approved user can be assigned the Admin role, log in successfully, and access their assigned role.")
    @Test
    public void registerApproveAssignRoleAndLoginTest() {

        // Generate new user registration details
        String[] userDetails = Allure.step(
                "Generate unique user registration details",
                () -> new String[] {
                        TestDataGenerator.generateFirstName(),
                        TestDataGenerator.generateLastName(),
                        TestDataGenerator.generateUniqueEmail(),
                        TestDataGenerator.generatePassword()
                }
        );

        String firstName = userDetails[0];
        String lastName = userDetails[1];
        String email = userDetails[2];
        String password = userDetails[3];

        // Retrieve the student group ID
        String groupId = Allure.step("Retrieve the Do Not Use group ID",
                () -> GroupRequestBuilder.getGroupIdByName("Do Not Use")
        );

        // Build the registration payload
        Map<String, Object> payload = UserPayloadBuilder.createRegistrationPayload(
                        firstName,
                        lastName,
                        email,
                        password,
                        password,
                        groupId
                );

        // Register the new user
        Response registrationResponse = Allure.step("Register the new user",
                () -> UserRequestBuilder.registerUser(payload)
        );

        // Print the registration response to identify why the API returned 400
        //registrationResponse.then().log().all();

        Assert.assertEquals(registrationResponse.getStatusCode(),
                201, "User registration should return HTTP 201"
        );


        // Extract the newly registered user's ID
        String userId = registrationResponse.jsonPath().getString("data.id");

        Assert.assertNotNull(userId, "Registered user ID should not be null"
        );

        // Retrieve the Super Admin authentication token
        String adminToken = Allure.step("Authenticate as Super Admin",
                () -> AuthManager.getAdminToken()
        );

        // Approve the newly registered user
        Response approvalResponse = Allure.step("Approve the newly registered user",
                () -> AdminRequestBuilder.approveUser(userId, adminToken)
        );

        Assert.assertEquals(approvalResponse.getStatusCode(), 200,
                "User approval should return HTTP 200"
        );

        // Assign the Admin role to the approved user
        Response roleResponse = Allure.step("Assign Admin role to the approved user",
                () -> AdminRequestBuilder.updateUserRole(
                        userId,
                        "admin",
                        adminToken
                )
        );

        // Verify that the role update was successful
        Assert.assertEquals(roleResponse.getStatusCode(),
                200,
                "Role update should return HTTP 200"
        );

        // Verify that the user was assigned the Admin role
        Assert.assertEquals(roleResponse.jsonPath().getString("data.role"), "admin",
                "User role should be updated to admin"
        );

        // Verify the API reports success
        Assert.assertTrue(roleResponse.jsonPath().getBoolean("success"),
                "Role update should be successful"
        );

        // Log in using the newly created Admin user's credentials
        Response loginResponse = Allure.step(
                "Log in using the newly created Admin user's credentials",
                () -> UserRequestBuilder.loginUser(email, password)
        );


        // Verify that login was successful
        Allure.step("Verify successful login and Admin role assignment", () -> {

            Assert.assertEquals(loginResponse.getStatusCode(),
                    200,
                    "Admin user login should return HTTP 200"
            );

            Assert.assertTrue(loginResponse.jsonPath().getBoolean("success"),
                    "Admin user login should be successful"
            );

            String userToken = loginResponse.jsonPath().getString("data.token");

            Assert.assertNotNull(userToken,
                    "Admin user login should return an authentication token"
            );

            Assert.assertFalse(userToken.isBlank(),
                    "Authentication token should not be blank"
            );

            Assert.assertEquals(loginResponse.jsonPath().getString("data.user.role"),
                    "admin",
                    "Logged-in user should have the Admin role"
            );

            Assert.assertEquals(loginResponse.jsonPath().getString("data.user.email"),
                    email,
                    "Logged-in email should match the registered user's email"
            );
        });

        System.out.println("User successfully registered, approved and assigned Admin role.");
        System.out.println("User ID: " + userId);
        System.out.println("User Email: " + email);
    }
}
