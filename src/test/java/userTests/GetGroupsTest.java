package userTests;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import requestBuilder.GroupRequestBuilder;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;

public class GetGroupsTest {

    /**
     * Verifies that the API successfully retrieves student groups.
     */

    @Epic("User Management API")
    @Feature("Group Management")
    @Story("Retrieve Student Group ID")
    @Description("Verifies that the API can retrieve the Do Not Use group ID and that the returned ID is not null or empty.")
    @Test
    public void getDoNotUseGroupIdTest() {

        // Send a GET request to retrieve available groups
        String groupId = Allure.step(
                "Retrieve the Do Not Use group ID",
                () -> GroupRequestBuilder.getGroupIdByName("Do Not Use")
        );

        // Print the complete API response in the test execution logs
        System.out.println("Do Not Use Group ID: " + groupId);
        Allure.step("Validate the retrieved group ID", () -> {

            Assert.assertNotNull(
                    groupId,
                    "Group ID should not be null"
            );

            Assert.assertFalse(
                    groupId.isEmpty(),
                    "Group ID should not be empty"
            );
        });
    }
}

