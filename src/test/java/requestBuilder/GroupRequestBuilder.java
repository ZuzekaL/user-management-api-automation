package requestBuilder;

import commons.Paths;
import config.ApiConfig;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class GroupRequestBuilder {

    public static Response getGroups() {

        return given()
                .spec(ApiConfig.getRequestSpecification())
                .when()
                .get(Paths.GET_GROUPS);
    }
}
