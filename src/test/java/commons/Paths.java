package commons;

public class Paths {

    // API Base URL
    public static final String BASE_URL =
            "https://www.ndosiautomation.co.za/APIDEV";

    // API Endpoints
    public static final String GET_GROUPS = "/groups";
    public static final String REGISTER_USER = "/register";
    public static final String LOGIN = "/login";

    // Admin Endpoints
    public static final String APPROVE_USER =
            "/admin/users/{id}/approve";

    public static final String UPDATE_USER_ROLE =
            "/admin/users/{id}/role";
}
