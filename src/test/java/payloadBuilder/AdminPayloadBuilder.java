package payloadBuilder;
import config.EnvironmentConfig;
import java.util.LinkedHashMap;
import java.util.Map;

public class AdminPayloadBuilder {

    public static Map<String, Object> createAdminLoginPayload() {

        // Create the login request payload
        Map<String, Object> loginPayload = new LinkedHashMap<>();

        // Retrieve credentials from the environment configuration
        loginPayload.put("email", EnvironmentConfig.getAdminEmail());
        loginPayload.put("password", EnvironmentConfig.getAdminPassword());

        return loginPayload;
    }

    public static Map<String, Object> createRoleUpdatePayload(String role) {

        // Create the role-update request payload
        Map<String, Object> rolePayload = new LinkedHashMap<>();

        // Add the new role
        rolePayload.put("role", role);

        return rolePayload;
    }

}
