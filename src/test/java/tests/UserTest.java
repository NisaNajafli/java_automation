package tests;

import base.BaseTest;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import utils.TestData;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertNull;

public class UserTest extends BaseTest {

    private static final String MOVCUD_OLMAYAN_ID = "9999999";

    private final List<String> yaradilanIdler = new ArrayList<>();

    @Test(description = "GET /users - siyahi array formatindadir ve elementler mecburi sahelere malikdir")
    public void userSiyahisiDuzgunStrukturdaGelir() {
        given()
                .spec(publicSpec)
        .when()
                .get("/users")
        .then()
                .log().ifValidationFails()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("$", instanceOf(List.class))
                .body("size()", greaterThan(0))
                .body("findAll { it.id == null }", hasSize(0))
                .body("findAll { it.name == null || it.name.trim().isEmpty() }", hasSize(0))
                .body("findAll { !it.email?.contains('@') }", hasSize(0))
                .body("findAll { it.password != null }", hasSize(0))
                .time(lessThan(5000L));
    }

    @Test(description = "GET /users/:id - tek user siyahidaki melumatla ust-uste dusur")
    public void movcudUserSiyahiIleEyniMelumatiQaytarir() {
        Map<String, Object> siyahidanUser = given()
                .spec(publicSpec)
        .when()
                .get("/users")
        .then()
                .log().ifValidationFails()
                .statusCode(200)
                .extract().jsonPath().getMap("[0]");

        userOxu(String.valueOf(siyahidanUser.get("id")), 200)
                .body("id", equalTo(siyahidanUser.get("id")))
                .body("name", equalTo(siyahidanUser.get("name")))
                .body("email", equalTo(siyahidanUser.get("email")))
                .body("role", equalTo(siyahidanUser.get("role")));
    }

    @Test(description = "GET /users/:id - movcud olmayan id ucun 404 qayidir")
    public void movcudOlmayanUserUcun404Qayidir() {
        userOxu(MOVCUD_OLMAYAN_ID, 404)
                .body("id", nullValue())
                .body("email", nullValue());
    }

    @Test(description = "POST /users - yeni user yaradilir ve cavab gonderilen data ile uygundur")
    public void yeniUserUgurlaYaradilir() {
        Map<String, Object> payload = TestData.newUserPayload();

        Map<String, Object> yaradilan = userYarat(payload);

        assertNotNull(yaradilan.get("id"), "id qaytarilmayib");
        assertEquals(yaradilan.get("name"), payload.get("name"));
        assertEquals(yaradilan.get("email"), payload.get("email"));
        assertEquals(yaradilan.get("role"), payload.get("role"));
        assertNull(yaradilan.get("password"), "cavabda password sizir");
    }

    @Test(description = "POST /users - mecburi sahe (email) olmadan sorgu redd edilir")
    public void mecburiSaheOlmadanUserYaradilmir() {
        Map<String, Object> yarimciqPayload = new HashMap<>();
        yarimciqPayload.put("name", "Emailsiz QA User");

        given()
                .spec(authSpec)
                .body(yarimciqPayload)
        .when()
                .post("/users")
        .then()
                .log().ifValidationFails()
                .statusCode(400);
    }

    @Test(description = "PUT /users/:id - deyisiklik server terefde tetbiq olunur")
    public void movcudUserYenilenir() {
        Map<String, Object> yaradilan = userYarat(TestData.newUserPayload());
        String id = String.valueOf(yaradilan.get("id"));
        String yeniAd = "Yenilenmis QA User";

        Map<String, Object> yenilenme = new HashMap<>();
        yenilenme.put("name", yeniAd);

        userYenile(id, yenilenme, 200).body("name", equalTo(yeniAd));

        userOxu(id, 200)
                .body("name", equalTo(yeniAd))
                .body("email", equalTo(yaradilan.get("email")));
    }

    @Test(description = "PUT /users/:id - movcud olmayan id yenilenmir")
    public void movcudOlmayanUserYenilenmir() {
        Map<String, Object> yenilenme = new HashMap<>();
        yenilenme.put("name", "Olmayan User");

        userYenile(MOVCUD_OLMAYAN_ID, yenilenme, 404);
    }

    @Test(description = "DELETE /users/:id - user silinir ve tesdiq cavabi qayidir")
    public void userUgurlaSilinir() {
        String id = String.valueOf(userYarat(TestData.newUserPayload()).get("id"));

        userSil(id)
                .body("id", equalTo(id))
                .body("message", not(emptyOrNullString()));
    }

    @Test(description = "DELETE /users/:id - silinmis id artiq GET ile tapilmir")
    public void silinmisUserArtiqMovcudDeyil() {
        String id = String.valueOf(userYarat(TestData.newUserPayload()).get("id"));

        userSil(id);

        userOxu(id, 404).body("id", nullValue());
    }

    @Test(description = "Bonus - tam axin: yarat, oxu, yenile, oxu, sil, tesdiqle")
    public void userTamHeyatDovru() {
        Map<String, Object> payload = TestData.newUserPayload();
        Map<String, Object> yaradilan = userYarat(payload);
        String id = String.valueOf(yaradilan.get("id"));

        userOxu(id, 200).body("name", equalTo(payload.get("name")));

        String yeniAd = "E2E Yenilenmis User";
        Map<String, Object> yenilenme = new HashMap<>();
        yenilenme.put("name", yeniAd);

        userYenile(id, yenilenme, 200);

        userOxu(id, 200)
                .body("name", equalTo(yeniAd))
                .body("email", equalTo(payload.get("email")));

        userSil(id).body("id", equalTo(id));

        userOxu(id, 404);
    }

    private Map<String, Object> userYarat(Map<String, Object> payload) {
        Map<String, Object> yaradilan = given()
                .spec(authSpec)
                .body(payload)
        .when()
                .post("/users")
        .then()
                .log().ifValidationFails()
                .statusCode(201)
                .extract().jsonPath().get();

        yaradilanIdler.add(String.valueOf(yaradilan.get("id")));
        return yaradilan;
    }

    private ValidatableResponse userOxu(String id, int gozlenilenStatus) {
        return given()
                .spec(publicSpec)
                .pathParam("id", id)
        .when()
                .get("/users/{id}")
        .then()
                .log().ifValidationFails()
                .statusCode(gozlenilenStatus);
    }

    private ValidatableResponse userYenile(String id, Map<String, Object> body, int gozlenilenStatus) {
        return given()
                .spec(authSpec)
                .pathParam("id", id)
                .body(body)
        .when()
                .put("/users/{id}")
        .then()
                .log().ifValidationFails()
                .statusCode(gozlenilenStatus);
    }

    private ValidatableResponse userSil(String id) {
        ValidatableResponse cavab = given()
                .spec(authSpec)
                .pathParam("id", id)
        .when()
                .delete("/users/{id}")
        .then()
                .log().ifValidationFails()
                .statusCode(200);

        yaradilanIdler.remove(id);
        return cavab;
    }

    @AfterClass(alwaysRun = true)
    public void testDatasiniTemizle() {
        for (String id : new ArrayList<>(yaradilanIdler)) {
            try {
                given()
                        .spec(authSpec)
                        .pathParam("id", id)
                .when()
                        .delete("/users/{id}");
            } catch (Exception e) {
                System.out.println("Cleanup: " + id + " -> " + e.getMessage());
            }
        }
        yaradilanIdler.clear();
    }
}
