package userTests;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import requestBuilder.GroupRequestBuilder;
import requestBuilder.UserRequestBuilder;
import payloadBuilder.UserPayloadBuilder;
import utils.TestDataGenerator;
import java.util.Map;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;

/**
 * Contains automated tests for user registration.
 */
public class RegisterUserTest {

    /**
     * Verifies that a new user can successfully submit
     * a registration request.
     */
    @Epic("User Management API")
    @Feature("User Registration")
    @Story("Register a New User")
    @Description("Verifies that a new user can successfully register by submitting valid details and that the API returns the correct user information with a pending approval status.")
    @Test
    public void registerUserTest() {

        // Generate random user registration details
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

        // Retrieve the ID of the "Do Not Use" group
        String groupId = Allure.step(
                "Retrieve the Do Not Use group ID",
                () -> GroupRequestBuilder.getGroupIdByName("Do Not Use")
        );

        // Build the registration payload
        Map<String, Object> payload = Allure.step(
                "Build the user registration payload",
                () -> UserPayloadBuilder.createRegistrationPayload(
                        firstName,
                        lastName,
                        email,
                        password,
                        password,
                        groupId
                )
        );
        // Send the registration request to the API
        Response response = Allure.step(
                "Submit the user registration request",
                () -> UserRequestBuilder.registerUser(payload)
        );

        // Print the API response for inspection
        response.then().log().all();

        // Verify HTTP status code
        Allure.step("Validate the registration response", () -> {

            // Verify HTTP status code
            Assert.assertEquals(response.getStatusCode(),
                    201,
                    "Expected HTTP status 201"
            );

            // Verify the success field
            Assert.assertTrue(response.jsonPath().getBoolean("success"),
                    "Registration should be successful"
            );

            // Verify the response message
            Assert.assertEquals(response.jsonPath().getString("message"),
                    "Registration submitted successfully. Your account is pending admin approval."
            );

            // Verify registered user details
            Assert.assertEquals(response.jsonPath().getString("data.firstName"), firstName);
            Assert.assertEquals(response.jsonPath().getString("data.lastName"), lastName);
            Assert.assertEquals(response.jsonPath().getString("data.email"), email);

            // Verify the selected group
            Assert.assertEquals(response.jsonPath().getString("data.groupId"), groupId);
            Assert.assertEquals(response.jsonPath().getString("data.groupName"), "Do Not Use");

            // Verify approval status
            Assert.assertEquals(response.jsonPath().getString("data.approvalStatus"), "pending");

            // Verify that the API generated a user ID
            Assert.assertNotNull(response.jsonPath().getString("data.id"),
                    "Registered user ID should not be null"
            );
        });
        // Print registration details without exposing the password
        System.out.println("User registration submitted successfully.");
        System.out.println("Registered Email: " + email);
    }

}
