package tests;

import base.baseTest;
import io.restassured.response.Response;
import jdk.jfr.ContentType;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class CreateUserTest extends baseTest {
    @Test
    public void createUser(){
        CreateUserRequest request = new CreateUserRequest("Swapnil", "QA Engineer");

        Object Content;
        Response response = given().header("Content-Type", "application/json")
                .body(request)
                .when()
                .post("/api/users")
                .then()
                .log().all()
                .extract().response();
        // Status Code Validation
        Assert.assertEquals(response.getStatusCode(), 201);
        // Response Body Validation
        Assert.assertEquals(response.jsonPath().getString("name"), "Swapnil");
        Assert.assertEquals(response.jsonPath().getString("job"), "QA Engineer");
        Assert.assertNotNull(response.jsonPath().getString("id"));
        Assert.assertNotNull(response.jsonPath().getString("createdAt"));
    }
}




