package tests;

import base.baseTest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class UpdateUserPatchTest extends baseTest {

    @Test
    public void updateUserUsingPATCH() {

        UpdateUserRequest request =
                new UpdateUserRequest("Swapnil", "Senior QA");

        Response response =
                given()
                        .header("Content-Type", "application/json")
                        .body(request)
                        .when()
                        .patch("/api/users/2")
                        .then()
                        .log().all()
                        .extract().response();

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("job"), "Senior QA");
        Assert.assertNotNull(response.jsonPath().getString("updatedAt"));
    }
}
