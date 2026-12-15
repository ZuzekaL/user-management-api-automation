package utils;
import com.github.javafaker.Faker;
import java.util.UUID;

/**
 * Generates random and unique test data for API automation.
 */
public class TestDataGenerator {

    // Create a Faker instance to generate random test data
    private static final Faker faker = new Faker();

    public static String generateFirstName() {
        return faker.name().firstName();
    }

    public static String generateLastName() {
        return faker.name().lastName();
    }

    public static String generateUniqueEmail() {
        return faker.internet().emailAddress()
                .replace("@", "." +
                        UUID.randomUUID().toString().substring(0, 8) + "@");
    }

    public static String generatePassword() {
        return faker.internet().password(8, 12, false, false, false) + "A1!";
    }
}
