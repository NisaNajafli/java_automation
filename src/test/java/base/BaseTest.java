package base;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeClass;
import utils.Config;
import utils.TokenManager;

public abstract class BaseTest {

    protected static RequestSpecification publicSpec;
    protected static RequestSpecification authSpec;

    @BeforeClass(alwaysRun = true)
    public void baseSetUp() {
        String baseUri = Config.get("baseUri");
        RestAssured.baseURI = baseUri;

        publicSpec = new RequestSpecBuilder()
                .setBaseUri(baseUri)
                .setAccept(ContentType.JSON)
                .build();

        authSpec = new RequestSpecBuilder()
                .addRequestSpecification(publicSpec)
                .setContentType(ContentType.JSON)
                .addHeader("Authorization", "Bearer " + TokenManager.adminToken())
                .build();
    }
}
