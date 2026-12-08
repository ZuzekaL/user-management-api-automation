package userTests;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import requestBuilder.GroupRequestBuilder;

public class GetGroupsTest {

    @Test
    public void getGroupsTest() {

        // Send GET request to retrieve available groups
        Response response = GroupRequestBuilder.getGroups();

        // Print the API response
        response.then().log().all();

        // Verify HTTP status code
        Assert.assertEquals(
                response.getStatusCode(),
                200,
                "Expected HTTP status 200 when retrieving groups"
        );
    }
}

