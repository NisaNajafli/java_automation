package utils;

import io.restassured.http.ContentType;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.notNullValue;

public final class TokenManager {

    private static String adminToken;

    private TokenManager() {
    }

    public static synchronized String adminToken() {
        if (adminToken == null) {
            Map<String, String> credentials = new HashMap<>();
            credentials.put("email", Config.get("admin.email"));
            credentials.put("password", Config.get("admin.password"));

            adminToken = given()
                    .baseUri(Config.get("baseUri"))
                    .contentType(ContentType.JSON)
                    .body(credentials)
            .when()
                    .post("/auth/login")
            .then()
                    .log().ifValidationFails()
                    .statusCode(200)
                    .body("token", notNullValue())
                    .extract().path("token");
        }
        return adminToken;
    }
}
