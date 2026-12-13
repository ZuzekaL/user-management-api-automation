package requestBuilder;
import commons.Paths;
import config.ApiConfig;
import io.restassured.response.Response;
import java.util.Map;
import static io.restassured.RestAssured.given;

//requestBuilder Its responsibility will be to send the registration payload to the /register endpoint using Rest-Assured.
public class UserRequestBuilder {

    /**
     * Sends a POST request to register a new user.
     *
     * @param payload Registration details required by the API.
     * @return Response received from the registration endpoint.
     */
    public static Response registerUser(Map<String, Object> payload) {

        return given()

                // Apply the common API configuration
                .spec(ApiConfig.getRequestSpecification())

                // Attach the registration payload as the request body
                .body(payload)

                // Specify that we are sending a POST request
                .when()

                // Send the request to the Register endpoint
                .post(Paths.REGISTER_USER);
    }

    /**
     * Logs in a registered user using their email and password.
     */
    public static Response loginUser(String email, String password) {

        Map<String, Object> loginPayload = new java.util.LinkedHashMap<>();

        loginPayload.put("email", email);
        loginPayload.put("password", password);

        return given()
                .spec(ApiConfig.getRequestSpecification())
                .body(loginPayload)
                .when()
                .post(Paths.LOGIN);
    }
}
