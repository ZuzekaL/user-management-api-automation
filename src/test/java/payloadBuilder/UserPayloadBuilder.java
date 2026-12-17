package payloadBuilder;
import java.util.LinkedHashMap;
import java.util.Map;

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

    public static Map<String, Object> createLoginPayload(
            String email,
            String password) {

        // Create the user login payload
        Map<String, Object> loginPayload = new LinkedHashMap<>();

        // Add the user's login credentials
        loginPayload.put("email", email);
        loginPayload.put("password", password);

        return loginPayload;
    }

}

