package API.Tests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class PostCRUDTest {

    private static final String BASE_URL = "https://jsonplaceholder.typicode.com";
    private static int postId;

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = BASE_URL;
    }

    // 🔹 CREATE (POST)
    @Test(priority = 1)
    public void createPost() {
        String requestBody = "{\n" +
                "  \"title\": \"Prince Test\",\n" +
                "  \"body\": \"This is a test post\",\n" +
                "  \"userId\": 1\n" +
                "}";

        postId =
        given()
            .contentType(ContentType.JSON)
            .body(requestBody)
        .when()
            .post("/posts")
        .then()
            .statusCode(201)
            .body("title", equalTo("Prince Test"))
            .body("body", containsString("test post"))
            .body("userId", equalTo(1))
            .body("id", notNullValue())
            .extract()
            .path("id");

        System.out.println("Created Post ID: " + postId);
    }

    // 🔹 READ (GET)
    @Test(priority = 2)
    public void getPost() {
        given()
        .when()
            .get("/posts/" + postId)
        .then()
            .statusCode(200)
            .body("id", equalTo(postId))
            .body("userId", greaterThan(0))
            .body("title", not(emptyOrNullString()))
            .body("body", not(emptyOrNullString()));
    }

    // 🔹 UPDATE (PUT)
    @Test(priority = 3)
    public void updatePost() {
        String updatedBody = "{\n" +
                "  \"id\": " + postId + ",\n" +
                "  \"title\": \"Updated Title\",\n" +
                "  \"body\": \"Updated body content\",\n" +
                "  \"userId\": 1\n" +
                "}";

        given()
            .contentType(ContentType.JSON)
            .body(updatedBody)
        .when()
            .put("/posts/" + postId)
        .then()
            .statusCode(200)
            .body("title", equalTo("Updated Title"))
            .body("body", containsString("Updated"))
            .body("id", equalTo(postId));
    }

    // 🔹 PARTIAL UPDATE (PATCH)
    @Test(priority = 4)
    public void patchPost() {
        String patchBody = "{ \"title\": \"Patched Title\" }";

        given()
            .contentType(ContentType.JSON)
            .body(patchBody)
        .when()
            .patch("/posts/" + postId)
        .then()
            .statusCode(200)
            .body("title", equalTo("Patched Title"));
    }

    // 🔹 DELETE
    @Test(priority = 5)
    public void deletePost() {

        given()
        .when()
            .delete("/posts/" + postId)
        .then()
            .statusCode(200);
    }
}