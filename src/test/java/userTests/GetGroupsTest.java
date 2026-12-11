package userTests;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import requestBuilder.GroupRequestBuilder;

public class GetGroupsTest {

    /**
     * Verifies that the API successfully retrieves student groups.
     */
    @Test
    public void getDoNotUseGroupIdTest() {

        // Send a GET request to retrieve available groups
        String groupId =
                GroupRequestBuilder.getGroupIdByName("Do Not Use");

        // Print the complete API response in the test execution logs
        System.out.println("Do Not Use Group ID: " + groupId);

        Assert.assertNotNull(
                groupId,
                "Group ID should not be null"
        );

        Assert.assertFalse(
                groupId.isEmpty(),
                "Group ID should not be empty"
        );
    }
}

