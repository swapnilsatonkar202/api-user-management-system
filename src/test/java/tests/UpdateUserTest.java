package tests;

import base.baseTest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class UpdateUserTest extends baseTest {

    @Test
    public void updateUserUsingPUT() {
        UpdateUserRequest request = new UpdateUserRequest("Swapnil", "QA Lead");
        Response response = given()
                .header("Content-Type", "application/json")
                .body(request)
                .when()
                .put("/api/users/2")
                .then()
                .log().all()
                .extract().response();
        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("name"), "Swapnil");
        Assert.assertEquals(response.jsonPath().getString("job"), "QA Lead");
        Assert.assertNotNull(response.jsonPath().getString("updatedAt"));
    }
    }
