package requestBuilder;
import commons.Paths;
import config.ApiConfig;
import config.EnvironmentConfig;
import io.restassured.response.Response;
import java.util.LinkedHashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

/**
 * Handles API requests related to admin operations.
 */
public class AdminRequestBuilder {

    /**
     * Authenticates the existing Super Admin account.
     *
     * @return Response containing the authentication token and user details.
     */
    public static Response adminLogin() {

        // Create a request payload for admin login
        Map<String, Object> loginPayload = new LinkedHashMap<>();

        // Retrieve existing admin credentials from the .env file
        loginPayload.put("email", EnvironmentConfig.getAdminEmail());
        loginPayload.put("password", EnvironmentConfig.getAdminPassword());

        // Send the login request to the API
        return given()
                .spec(ApiConfig.getRequestSpecification())
                .body(loginPayload)
                .when()
                .post(Paths.LOGIN);
    }


    /**
     * Approves a pending user registration using the Super Admin token.
     *
     * @param userId ID of the user to approve.
     * @param token  Super Admin authentication token.
     * @return Response received from the approval endpoint.
     */
    public static Response approveUser(String userId, String token) {

        // Send the approval request using the Super Admin token
        return given()
                .spec(ApiConfig.getRequestSpecification())

                // Attach the JWT token for authentication
                .auth()
                .oauth2(token)

                // Execute the PUT request
                .when()

                // Replace {id} with the registered user's ID
                .put(Paths.APPROVE_USER, userId);
    }


    /**
     * Updates a user's role using Super Admin authentication.
     *
     * @param userId ID of the user whose role will be updated.
     * @param role   New role to assign.
     * @param token  Super Admin authentication token.
     * @return Response received from the role-update endpoint.
     */
    public static Response updateUserRole(
            String userId,
            String role,
            String token) {

        // Create the request body containing the new role
        Map<String, Object> rolePayload = new LinkedHashMap<>();
        rolePayload.put("role", role);

        // Send the authenticated role-update request
        return given()
                .spec(ApiConfig.getRequestSpecification())

                // Attach the Super Admin JWT token
                .auth()
                .oauth2(token)

                // Attach the role payload
                .body(rolePayload)

                // Execute the PUT request
                .when()

                // Replace {id} with the user's ID
                .put(Paths.UPDATE_USER_ROLE, userId);
    }


}
