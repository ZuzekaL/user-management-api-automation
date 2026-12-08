package config;

import commons.Paths;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

import static io.restassured.http.ContentType.JSON;

public class ApiConfig {

    public static RequestSpecification getRequestSpecification() {

        return new RequestSpecBuilder()
                .setBaseUri(Paths.BASE_URL)
                .setContentType(JSON)
                .setAccept(JSON)
                .build();
    }
}
