package payloadBuilder;



//What is a payload? A payload is the data we send to an API when making a request for example :registration

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Builds request payloads for user-related API operations.
 */
public class UserPayloadBuilder {

    /**
     * Creates the request body required to register a new user.
     *
     * @param firstName      User's first name.
     * @param lastName       User's surname.
     * @param email          User's unique email address.
     * @param password       User's password.
     * @param confirmPassword Confirmation of the password.
     * @param groupId        ID of the selected student group.
     * @return Map containing the registration request data.
     */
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

