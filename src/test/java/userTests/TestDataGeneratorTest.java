package userTests;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.TestDataGenerator;

/**
 * Tests the TestDataGenerator utility class.
 */
public class TestDataGeneratorTest {

    @Test
    public void generateUserTestDataTest() {

        // Generate random user details using Faker
        String firstName = TestDataGenerator.generateFirstName();
        String lastName = TestDataGenerator.generateLastName();
        String email = TestDataGenerator.generateUniqueEmail();
        String password = TestDataGenerator.generatePassword();

        // Generate another email to verify uniqueness
        String secondEmail = TestDataGenerator.generateUniqueEmail();

        // Verify that generated email addresses are unique
        Assert.assertNotEquals(email, secondEmail, "Generated email addresses should be unique");

        // Verify that the first name is not null or empty
        Assert.assertNotNull(firstName, "First name should not be null");
        Assert.assertFalse(firstName.isEmpty(), "First name should not be empty");

        // Verify that the last name is not null or empty
        Assert.assertNotNull(lastName, "Last name should not be null");
        Assert.assertFalse(lastName.isEmpty(), "Last name should not be empty");

        // Verify that the email is valid in basic format
        Assert.assertNotNull(email, "Email should not be null");
        Assert.assertTrue(email.contains("@"), "Email should contain @");

        // Verify that the password meets the minimum length
        Assert.assertNotNull(password, "Password should not be null");
        Assert.assertTrue(password.length() >= 6,
                "Password should contain at least 6 characters");

        // Print generated user details (do not print the password)
        System.out.println("Generated First Name: " + firstName);
        System.out.println("Generated Last Name: " + lastName);
        System.out.println("Generated Email: " + email);
        System.out.println("Test data generation completed successfully.");
    }
}
