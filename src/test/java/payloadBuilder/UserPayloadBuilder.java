package payloadBuilder;
import java.util.LinkedHashMap;
import java.util.Map;

//What is a payload? A payload is the data we send to an API when making a request for example :registration

/**
 * Builds request payloads for user-related API operations.
 */
public class UserPayloadBuilder {


     // Creates the request body required to register a new user.

    public static Map<String, Object> createRegistrationPayload(
            String firstName,
            String lastName,
            String email,
            String password,
            String confirmPassword,
            String groupId) {

        // Create a map to store the registration details
        Map<String, Object> payload = new LinkedHashMap<>();

        // Add the required registration fields
        payload.put("firstName", firstName);
        payload.put("lastName", lastName);
        payload.put("email", email);
        payload.put("password", password);
        payload.put("confirmPassword", confirmPassword);
        payload.put("groupId", groupId);

        // Return the completed registration payload
        return payload;
    }
}

