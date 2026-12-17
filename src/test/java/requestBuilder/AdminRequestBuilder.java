package requestBuilder;
import commons.Paths;
import config.ApiConfig;
import config.EnvironmentConfig;
import io.restassured.response.Response;
import java.util.LinkedHashMap;
import java.util.Map;
import static io.restassured.RestAssured.given;
import payloadBuilder.AdminPayloadBuilder;

public class AdminRequestBuilder {

    public static Response adminLogin() {

        // Create a request payload for admin login
        Map<String, Object> loginPayload = AdminPayloadBuilder.createAdminLoginPayload();
        // Send the login request to the API
        return given()
                .spec(ApiConfig.getRequestSpecification())
                .body(loginPayload)
                .when()
                .post(Paths.LOGIN);
    }

    public static Response approveUser(String userId, String token) {

        // Send the approval request using the Super Admin token
        return given().spec(ApiConfig.getRequestSpecification())

                // Attach the JWT token for authentication
                .auth()
                .oauth2(token) //Tells Rest-Assured to use the supplied token as an OAuth 2.0 Bearer token.

                // Execute the PUT request
                .when()

                // Replace {id} with the registered user's ID
                .put(Paths.APPROVE_USER, userId);
    }

    public static Response updateUserRole(
            String userId,
            String role,
            String token) {


        // Get the role-update payload from AdminPayloadBuilder
        Map<String, Object> rolePayload = AdminPayloadBuilder.createRoleUpdatePayload(role);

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
