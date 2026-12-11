package userTests;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import requestBuilder.GroupRequestBuilder;
import requestBuilder.UserRequestBuilder;
import payloadBuilder.UserPayloadBuilder;
import utils.TestDataGenerator;

import java.util.Map;

/**
 * Contains automated tests for user registration.
 */
public class RegisterUserTest {

    /**
     * Verifies that a new user can successfully submit
     * a registration request.
     */

    @Test
    public void registerUserTest() {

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

        // Send the registration request to the API
        Response response = UserRequestBuilder.registerUser(payload);

        // Print the API response for inspection
        response.then().log().all();

        // Verify HTTP status code
        Assert.assertEquals(
                response.getStatusCode(),
                201,
                "Expected HTTP status 201"
        );

        // Verify the success field
        Assert.assertTrue(
                response.jsonPath().getBoolean("success"),
                "Registration should be successful"
        );

        // Verify the response message
        Assert.assertEquals(
                response.jsonPath().getString("message"),
                "Registration submitted successfully. Your account is pending admin approval."
        );

        // Verify registered user details
        Assert.assertEquals(
                response.jsonPath().getString("data.firstName"),
                firstName
        );

        Assert.assertEquals(
                response.jsonPath().getString("data.lastName"),
                lastName
        );

        Assert.assertEquals(
                response.jsonPath().getString("data.email"),
                email
        );

        // Verify the selected group
        Assert.assertEquals(
                response.jsonPath().getString("data.groupId"),
                groupId
        );

        Assert.assertEquals(
                response.jsonPath().getString("data.groupName"),
                "Do Not Use"
        );

        // Verify approval status
        Assert.assertEquals(
                response.jsonPath().getString("data.approvalStatus"),
                "pending"
        );

        // Verify that the API generated a user ID
        Assert.assertNotNull(
                response.jsonPath().getString("data.id"),
                "Registered user ID should not be null"
        );

        // Print registration details without exposing the password
        System.out.println("User registration submitted successfully.");
        System.out.println("Registered Email: " + email);
    }

}
