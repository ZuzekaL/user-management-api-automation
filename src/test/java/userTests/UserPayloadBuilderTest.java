package userTests;

import org.testng.Assert;
import org.testng.annotations.Test;
import payloadBuilder.UserPayloadBuilder;
import requestBuilder.GroupRequestBuilder;
import utils.TestDataGenerator;

import java.util.Map;

/**
 * Tests the creation of user registration payloads.
 */
public class UserPayloadBuilderTest {

    /**
     * Verifies that all required registration details
     * are correctly added to the payload.
     */
    @Test
    public void createRegistrationPayloadTest() {

        // Generate random user details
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

        // Verify that the payload is not null
        Assert.assertNotNull(payload,
                "Registration payload should not be null");

        // Verify that all required fields are present
        Assert.assertEquals(payload.get("firstName"), firstName);
        Assert.assertEquals(payload.get("lastName"), lastName);
        Assert.assertEquals(payload.get("email"), email);
        Assert.assertEquals(payload.get("password"), password);
        Assert.assertEquals(payload.get("confirmPassword"), password);
        Assert.assertEquals(payload.get("groupId"), groupId);

        // Verify that the payload contains six fields
        Assert.assertEquals(payload.size(), 6,
                "Payload should contain six registration fields");

        // Print the payload details without exposing the password
        System.out.println("Registration payload created successfully.");
        System.out.println("First Name: " + firstName);
        System.out.println("Last Name: " + lastName);
        System.out.println("Email: " + email);
        System.out.println("Group ID: " + groupId);
    }
}