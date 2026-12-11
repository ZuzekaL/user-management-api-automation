package requestBuilder;

import commons.Paths;
import config.ApiConfig;
import io.restassured.response.Response;

import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;

/**
 * Handles API requests related to student groups.
 * This class is responsible for communicating with the Groups endpoint.
 */
public class GroupRequestBuilder {
    /**
     * Sends a GET request to retrieve all active student groups.
     *
     * @return Response containing the groups retrieved from the API.
     */
    public static Response getGroups() {

        return given()
                .spec(ApiConfig.getRequestSpecification())// Apply the common API configuration (base URL and JSON headers)
                .when()  // Specify that we are sending a GET request
                .get(Paths.GET_GROUPS); // Call the Groups endpoint
    }

    /**
     * Searches for a group by its name and returns its ID.
     *
     * @param groupName Name of the group to search for.
     * @return ID of the matching group.
     */
    public static String getGroupIdByName(String groupName) {
       // Retrieve the groups by calling the GET Groups API
        Response response = getGroups();

        if (response.getStatusCode() != 200) {
            throw new RuntimeException("Failed to retrieve groups");
        }
      // Extract the list of groups from the "data" field in the JSON response
        List<Map<String, Object>> groups =
                response.jsonPath().getList("data");


        // Loop through each group returned by the API
        for (Map<String, Object> group : groups) {

            // Compare the current group's name with the requested group name
            if (groupName.equals(group.get("Name"))) {
                return String.valueOf(group.get("Id")); // Return the ID of the matching group
            }
        }

        throw new RuntimeException(
                "Group not found: " + groupName
        );
    }
}
